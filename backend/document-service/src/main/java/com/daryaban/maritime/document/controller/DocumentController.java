package com.daryaban.maritime.document.controller;

import com.daryaban.maritime.document.dto.LegalDocumentResponse;
import com.daryaban.maritime.document.model.LegalDocument;
import com.daryaban.maritime.document.repository.LegalDocumentRepository;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(".pdf", ".doc", ".docx");
    private static final byte[] PDF_MAGIC = "%PDF-".getBytes(StandardCharsets.US_ASCII);

    private final LegalDocumentRepository repository;
    private final Path documentsRoot;

    public DocumentController(
            LegalDocumentRepository repository,
            @Value("${app.storage.documents-dir:./uploads/documents}") String documentsDir
    ) {
        this.repository = repository;
        this.documentsRoot = Paths.get(documentsDir).toAbsolutePath().normalize();
    }

    @PostConstruct
    void initStorage() throws IOException {
        Files.createDirectories(documentsRoot);
    }

    @GetMapping
    public List<LegalDocumentResponse> listDocuments(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String language
    ) {
        String catFilter = category == null ? "" : category.trim().toLowerCase(Locale.ROOT);
        String query = q == null ? "" : q.trim().toLowerCase(Locale.ROOT);
        String langFilter = language == null ? "" : language.trim().toLowerCase(Locale.ROOT);

        return repository.findAllByOrderByFeaturedDescUploadedAtDesc().stream()
                .filter(doc -> catFilter.isEmpty()
                        || (doc.getCategory() != null && doc.getCategory().toLowerCase(Locale.ROOT).equals(catFilter)))
                .filter(doc -> langFilter.isEmpty()
                        || (doc.getLanguage() != null && doc.getLanguage().toLowerCase(Locale.ROOT).contains(langFilter)))
                .filter(doc -> query.isEmpty()
                        || containsIgnoreCase(doc.getTitle(), query)
                        || containsIgnoreCase(doc.getDescription(), query)
                        || containsIgnoreCase(doc.getReferenceNumber(), query)
                        || containsIgnoreCase(doc.getOriginalFileName(), query))
                .map(LegalDocumentResponse::from)
                .toList();
    }

    @GetMapping("/categories")
    public List<Map<String, Object>> listCategories() {
        Map<String, Long> counts = new LinkedHashMap<>();
        for (LegalDocument doc : repository.findAllByOrderByFeaturedDescUploadedAtDesc()) {
            if (doc.getCategory() != null) {
                counts.merge(doc.getCategory(), 1L, Long::sum);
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

    @GetMapping("/{id}")
    public LegalDocumentResponse getDocument(@PathVariable Long id) {
        LegalDocument doc = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "سند مورد نظر یافت نشد"));
        return LegalDocumentResponse.from(doc);
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<LegalDocumentResponse> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam("category") String category,
            @RequestParam(value = "referenceNumber", required = false) String referenceNumber,
            @RequestParam(value = "publicationYear", required = false) Integer publicationYear,
            @RequestParam(value = "language", required = false, defaultValue = "فارسی") String language,
            @RequestParam("description") String description,
            @RequestParam(value = "featured", required = false, defaultValue = "false") Boolean featured
    ) {
        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "فایل سند انتخاب نشده است");
        }
        if (title == null || title.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "عنوان سند الزامی است");
        }
        if (category == null || category.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "دسته‌بندی سند الزامی است");
        }
        if (description == null || description.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "توضیحات سند الزامی است");
        }

        String originalName = file.getOriginalFilename() == null
                ? "document.pdf"
                : Paths.get(file.getOriginalFilename()).getFileName().toString();
        String ext = extractExtension(originalName);
        if (!ALLOWED_EXTENSIONS.contains(ext)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "فقط فایل‌های PDF و اسناد Word (.doc/.docx) قابل بارگذاری هستند"
            );
        }

        if (".pdf".equals(ext)) {
            verifyPdfSignature(file);
        }

        String storedFileName = "law-" + UUID.randomUUID() + ext;
        Path target = documentsRoot.resolve(storedFileName).normalize();
        if (!target.startsWith(documentsRoot)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "مسیر فایل نامعتبر است");
        }

        try {
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "خطا در ذخیره فایل روی سرور", ex);
        }

        LegalDocument doc = new LegalDocument();
        doc.setTitle(title.trim());
        doc.setCategory(category.trim());
        doc.setReferenceNumber(referenceNumber == null ? null : referenceNumber.trim());
        doc.setPublicationYear(publicationYear);
        doc.setLanguage(language == null || language.isBlank() ? "فارسی" : language.trim());
        doc.setDescription(description.trim());
        doc.setOriginalFileName(originalName);
        doc.setStoredFileName(storedFileName);
        doc.setContentType(resolveContentType(ext, file.getContentType()));
        doc.setFileSizeBytes(file.getSize());
        doc.setDownloadCount(0L);
        doc.setFeatured(Boolean.TRUE.equals(featured));

        LegalDocument saved = repository.save(doc);
        return ResponseEntity.status(HttpStatus.CREATED).body(LegalDocumentResponse.from(saved));
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadDocument(@PathVariable Long id) {
        LegalDocument doc = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "سند مورد نظر یافت نشد"));
        doc.setDownloadCount((doc.getDownloadCount() == null ? 0L : doc.getDownloadCount()) + 1L);
        repository.save(doc);
        return streamFile(doc, true);
    }

    @GetMapping("/{id}/preview")
    public ResponseEntity<Resource> previewDocument(@PathVariable Long id) {
        LegalDocument doc = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "سند مورد نظر یافت نشد"));
        return streamFile(doc, false);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable Long id) {
        LegalDocument doc = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "سند مورد نظر یافت نشد"));
        Path file = documentsRoot.resolve(doc.getStoredFileName()).normalize();
        if (file.startsWith(documentsRoot)) {
            try {
                Files.deleteIfExists(file);
            } catch (IOException ignored) {
                // Proceed with metadata cleanup
            }
        }
        repository.delete(doc);
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<Resource> streamFile(LegalDocument doc, boolean attachment) {
        Path file = documentsRoot.resolve(doc.getStoredFileName()).normalize();
        if (!file.startsWith(documentsRoot) || !Files.exists(file)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "فایل فیزیکی سند یافت نشد");
        }
        try {
            Resource resource = new UrlResource(file.toUri());
            String dispositionType = attachment ? "attachment" : "inline";
            String encodedName = URLEncoder.encode(doc.getOriginalFileName(), StandardCharsets.UTF_8)
                    .replace("+", "%20");
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, dispositionType + "; filename*=UTF-8''" + encodedName)
                    .contentType(MediaType.parseMediaType(doc.getContentType()))
                    .body(resource);
        } catch (IOException ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "خطا در خواندن فایل", ex);
        }
    }

    private static void verifyPdfSignature(MultipartFile file) {
        byte[] header = new byte[PDF_MAGIC.length];
        try (InputStream is = file.getInputStream()) {
            int read = is.read(header);
            if (read < PDF_MAGIC.length || !Arrays.equals(header, PDF_MAGIC)) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "فایل انتخاب‌شده یک PDF معتبر نیست"
                );
            }
        } catch (IOException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "خطا در بررسی ساختار فایل PDF", ex);
        }
    }

    private static String resolveContentType(String ext, String provided) {
        if (".pdf".equals(ext)) {
            return MediaType.APPLICATION_PDF_VALUE;
        }
        if (provided != null && !provided.isBlank()) {
            return provided;
        }
        return MediaType.APPLICATION_OCTET_STREAM_VALUE;
    }

    private static String extractExtension(String filename) {
        int idx = filename.lastIndexOf('.');
        return idx < 0 ? "" : filename.substring(idx).toLowerCase(Locale.ROOT);
    }

    private static boolean containsIgnoreCase(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }
}
