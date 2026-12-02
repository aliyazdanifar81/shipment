package com.daryaban.maritime.consultation.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ConsultationRequest(
        @NotBlank(message = "نام و نام خانوادگی الزامی است")
        @Size(max = 160, message = "نام بیش از حد طولانی است")
        String fullName,

        @Size(max = 200)
        String companyName,

        @NotBlank(message = "شماره تماس الزامی است")
        @Size(min = 7, max = 30, message = "شماره تماس معتبر وارد کنید")
        String phoneNumber,

        @NotBlank(message = "ایمیل الزامی است")
        @Email(message = "فرمت ایمیل معتبر نیست")
        String email,

        @NotBlank(message = "موضوع حقوقی را انتخاب کنید")
        String practiceArea,

        String urgency,

        Long preferredLawyerId,

        String preferredLawyerName,

        @NotBlank(message = "شرح سوال حقوقی الزامی است")
        @Size(min = 10, max = 5000, message = "سوال حقوقی باید حداقل ۱۰ کاراکتر باشد")
        String question
) {
}
