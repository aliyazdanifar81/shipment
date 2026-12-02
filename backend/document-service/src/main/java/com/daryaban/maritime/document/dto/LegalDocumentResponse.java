package com.daryaban.maritime.document.dto;

import com.daryaban.maritime.document.model.LegalDocument;
import java.time.Instant;

public record LegalDocumentResponse(
        Long id,
        String title,
        String category,
        String referenceNumber,
        Integer publicationYear,
        String language,
        String description,
        String originalFileName,
        String contentType,
        Long fileSizeBytes,
        Long downloadCount,
        Boolean featured,
        Instant uploadedAt,
        String downloadUrl,
        String previewUrl
) {
    public static LegalDocumentResponse from(LegalDocument doc) {
        return new LegalDocumentResponse(
                doc.getId(),
                doc.getTitle(),
                doc.getCategory(),
                doc.getReferenceNumber(),
                doc.getPublicationYear(),
                doc.getLanguage(),
                doc.getDescription(),
                doc.getOriginalFileName(),
                doc.getContentType(),
                doc.getFileSizeBytes(),
                doc.getDownloadCount(),
                doc.getFeatured(),
                doc.getUploadedAt(),
                "/api/documents/" + doc.getId() + "/download",
                "/api/documents/" + doc.getId() + "/preview"
        );
    }
}
