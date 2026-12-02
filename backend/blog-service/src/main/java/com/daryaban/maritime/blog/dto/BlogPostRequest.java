package com.daryaban.maritime.blog.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record BlogPostRequest(
        @NotBlank(message = "عنوان مقاله الزامی است") String title,
        String slug,
        @NotBlank(message = "خلاصه مقاله الزامی است") String excerpt,
        @NotBlank(message = "متن کامل مقاله الزامی است") String content,
        @NotBlank(message = "دسته‌بندی الزامی است") String category,
        @NotBlank(message = "نام نویسنده الزامی است") String authorName,
        String authorTitle,
        Long authorLawyerId,
        @Min(1) @Max(60) Integer readTimeMinutes,
        String coverImageUrl,
        List<String> tags,
        Boolean published,
        Boolean featured
) {
}
