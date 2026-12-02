package com.daryaban.maritime.blog.controller;

import com.daryaban.maritime.blog.dto.BlogPostRequest;
import com.daryaban.maritime.blog.dto.BlogPostResponse;
import com.daryaban.maritime.blog.model.BlogPost;
import com.daryaban.maritime.blog.repository.BlogPostRepository;
import jakarta.validation.Valid;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/blog")
public class BlogController {

    private final BlogPostRepository blogPostRepository;

    public BlogController(BlogPostRepository blogPostRepository) {
        this.blogPostRepository = blogPostRepository;
    }

    @GetMapping("/posts")
    public List<BlogPostResponse> listPosts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "true") boolean publishedOnly
    ) {
        String catFilter = category == null ? "" : category.trim().toLowerCase(Locale.ROOT);
        String query = q == null ? "" : q.trim().toLowerCase(Locale.ROOT);

        return blogPostRepository.findAllByOrderByCreatedAtDesc().stream()
                .filter(post -> !publishedOnly || Boolean.TRUE.equals(post.getPublished()))
                .filter(post -> catFilter.isEmpty()
                        || (post.getCategory() != null && post.getCategory().toLowerCase(Locale.ROOT).equals(catFilter)))
                .filter(post -> query.isEmpty()
                        || containsIgnoreCase(post.getTitle(), query)
                        || containsIgnoreCase(post.getExcerpt(), query)
                        || containsIgnoreCase(post.getContent(), query)
                        || containsIgnoreCase(post.getAuthorName(), query))
                .map(BlogPostResponse::from)
                .toList();
    }

    @GetMapping("/posts/{slugOrId}")
    public BlogPostResponse getPost(@PathVariable String slugOrId) {
        Optional<BlogPost> postOpt = Optional.empty();
        if (slugOrId.chars().allMatch(Character::isDigit)) {
            postOpt = blogPostRepository.findById(Long.parseLong(slugOrId));
        }
        if (postOpt.isEmpty()) {
            postOpt = blogPostRepository.findBySlug(slugOrId);
        }
        BlogPost post = postOpt.orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "مقاله مورد نظر یافت نشد"));
        return BlogPostResponse.from(post);
    }

    @GetMapping("/categories")
    public List<Map<String, Object>> listCategories() {
        Map<String, Long> counts = new LinkedHashMap<>();
        for (BlogPost post : blogPostRepository.findAllByOrderByCreatedAtDesc()) {
            if (Boolean.TRUE.equals(post.getPublished()) && post.getCategory() != null) {
                counts.merge(post.getCategory(), 1L, Long::sum);
            }
        }
        return counts.entrySet().stream()
                .map(entry -> {
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("name", entry.getKey());
                    item.put("count", entry.getValue());
                    return item;
                })
                .toList();
    }

    @PostMapping("/posts")
    public ResponseEntity<BlogPostResponse> createPost(@Valid @RequestBody BlogPostRequest request) {
        BlogPost post = new BlogPost();
        applyRequest(post, request);
        post.setSlug(resolveUniqueSlug(request.slug(), request.title()));
        BlogPost saved = blogPostRepository.save(post);
        return ResponseEntity.status(HttpStatus.CREATED).body(BlogPostResponse.from(saved));
    }

    @PutMapping("/posts/{id}")
    public BlogPostResponse updatePost(@PathVariable Long id, @Valid @RequestBody BlogPostRequest request) {
        BlogPost post = blogPostRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "مقاله مورد نظر یافت نشد"));
        applyRequest(post, request);
        if (request.slug() != null && !request.slug().isBlank() && !request.slug().equals(post.getSlug())) {
            post.setSlug(resolveUniqueSlug(request.slug(), request.title()));
        }
        return BlogPostResponse.from(blogPostRepository.save(post));
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        if (!blogPostRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "مقاله مورد نظر یافت نشد");
        }
        blogPostRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void applyRequest(BlogPost post, BlogPostRequest request) {
        post.setTitle(request.title().trim());
        post.setExcerpt(request.excerpt().trim());
        post.setContent(request.content().trim());
        post.setCategory(request.category().trim());
        post.setAuthorName(request.authorName().trim());
        post.setAuthorTitle(request.authorTitle() == null ? "وکیل و پژوهشگر حقوق دریایی" : request.authorTitle().trim());
        post.setAuthorLawyerId(request.authorLawyerId());
        post.setReadTimeMinutes(request.readTimeMinutes() == null ? estimateReadTime(request.content()) : request.readTimeMinutes());
        post.setCoverImageUrl(request.coverImageUrl());
        post.setTags(request.tags());
        post.setPublished(request.published() == null ? Boolean.TRUE : request.published());
        post.setFeatured(request.featured() == null ? Boolean.FALSE : request.featured());
    }

    private String resolveUniqueSlug(String requestedSlug, String title) {
        String candidate = (requestedSlug != null && !requestedSlug.isBlank())
                ? sanitizeSlug(requestedSlug)
                : sanitizeSlug(title);
        if (candidate.isBlank()) {
            candidate = "article-" + UUID.randomUUID().toString().substring(0, 8);
        }
        if (!blogPostRepository.existsBySlug(candidate)) {
            return candidate;
        }
        return candidate + "-" + UUID.randomUUID().toString().substring(0, 6);
    }

    private static String sanitizeSlug(String raw) {
        String cleaned = raw.trim()
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^\\p{L}\\p{Nd}\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
        return cleaned.length() > 120 ? cleaned.substring(0, 120) : cleaned;
    }

    private static int estimateReadTime(String content) {
        int words = content == null ? 0 : content.trim().split("\\s+").length;
        return Math.max(2, (int) Math.ceil(words / 180.0));
    }

    private static boolean containsIgnoreCase(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }
}
