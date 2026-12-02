package com.daryaban.maritime.consultation.dto;

import com.daryaban.maritime.consultation.model.LegalConsultation;
import java.time.Instant;

public record ConsultationResponse(
        Long id,
        String trackingCode,
        String fullName,
        String companyName,
        String phoneNumber,
        String email,
        String practiceArea,
        String urgency,
        Long preferredLawyerId,
        String preferredLawyerName,
        String question,
        String attachmentFileName,
        String attachmentUrl,
        Long attachmentSizeBytes,
        String status,
        String expertReply,
        String assignedExpertName,
        Instant createdAt,
        Instant updatedAt
) {
    public static ConsultationResponse from(LegalConsultation entity) {
        String attachmentUrl = entity.getAttachmentStoredName() == null
                ? null
                : "/api/consultations/" + entity.getId() + "/attachment";
        return new ConsultationResponse(
                entity.getId(),
                entity.getTrackingCode(),
                entity.getFullName(),
                entity.getCompanyName(),
                entity.getPhoneNumber(),
                entity.getEmail(),
                entity.getPracticeArea(),
                entity.getUrgency(),
                entity.getPreferredLawyerId(),
                entity.getPreferredLawyerName(),
                entity.getQuestion(),
                entity.getAttachmentFileName(),
                attachmentUrl,
                entity.getAttachmentSizeBytes(),
                entity.getStatus(),
                entity.getExpertReply(),
                entity.getAssignedExpertName(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
