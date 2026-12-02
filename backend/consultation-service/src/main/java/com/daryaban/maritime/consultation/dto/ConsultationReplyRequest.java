package com.daryaban.maritime.consultation.dto;

import jakarta.validation.constraints.NotBlank;

public record ConsultationReplyRequest(
        @NotBlank(message = "وضعیت پرونده الزامی است") String status,
        String assignedExpertName,
        @NotBlank(message = "متن پاسخ کارشناس الزامی است") String expertReply
) {
}
