package com.daryaban.maritime.blog.dto;

import com.daryaban.maritime.blog.model.BlogPost;
import java.time.Instant;
import java.util.List;

public record BlogPostResponse(
        Long id,
        String slug,
        String title,
        String excerpt,
        String content,
        String category,
        String authorName,
        String authorTitle,
        Long authorLawyerId,
        Integer readTimeMinutes,
        String coverImageUrl,
        List<String> tags,
        Boolean published,
        Boolean featured,
        Instant createdAt,
        Instant updatedAt
) {
    public static BlogPostResponse from(BlogPost post) {
        return new BlogPostResponse(
                post.getId(),
                post.getSlug(),
                post.getTitle(),
                post.getExcerpt(),
                post.getContent(),
                post.getCategory(),
                post.getAuthorName(),
                post.getAuthorTitle(),
                post.getAuthorLawyerId(),
                post.getReadTimeMinutes(),
                post.getCoverImageUrl(),
                post.getTags(),
                post.getPublished(),
                post.getFeatured(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}
