package com.daryaban.maritime.lawyer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record LawyerRequest(
        @NotBlank(message = "نام کامل وکیل الزامی است") String fullName,
        String englishName,
        @NotBlank(message = "عنوان شغلی الزامی است") String title,
        @NotBlank(message = "حوزه تخصص دریایی الزامی است") String specialization,
        String barLicenseNumber,
        @NotNull(message = "سابقه کاری الزامی است") @Min(1) @Max(70) Integer yearsOfExperience,
        String profileImageUrl,
        @NotBlank(message = "خلاصه معرفی الزامی است") String shortBio,
        @NotBlank(message = "متن کامل رزومه الزامی است") String fullBiography,
        @NotBlank(message = "سوابق تحصیلی الزامی است") String education,
        String languages,
        String jurisdictions,
        @Email(message = "ایمیل معتبر نیست") String email,
        String phoneExtension,
        Boolean featured,
        Integer displayOrder,
        List<String> notableCases,
        List<String> certifications,
        List<String> practiceTags
) {
}
