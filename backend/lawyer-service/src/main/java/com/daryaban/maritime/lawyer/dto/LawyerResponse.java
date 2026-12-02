package com.daryaban.maritime.lawyer.dto;

import com.daryaban.maritime.lawyer.model.Lawyer;
import java.util.List;

public record LawyerResponse(
        Long id,
        String fullName,
        String englishName,
        String title,
        String specialization,
        String barLicenseNumber,
        Integer yearsOfExperience,
        String profileImageUrl,
        String shortBio,
        String fullBiography,
        String education,
        String languages,
        String jurisdictions,
        String email,
        String phoneExtension,
        Boolean featured,
        Integer displayOrder,
        List<String> notableCases,
        List<String> certifications,
        List<String> practiceTags
) {
    public static LawyerResponse from(Lawyer lawyer) {
        return new LawyerResponse(
                lawyer.getId(),
                lawyer.getFullName(),
                lawyer.getEnglishName(),
                lawyer.getTitle(),
                lawyer.getSpecialization(),
                lawyer.getBarLicenseNumber(),
                lawyer.getYearsOfExperience(),
                lawyer.getProfileImageUrl(),
                lawyer.getShortBio(),
                lawyer.getFullBiography(),
                lawyer.getEducation(),
                lawyer.getLanguages(),
                lawyer.getJurisdictions(),
                lawyer.getEmail(),
                lawyer.getPhoneExtension(),
                lawyer.getFeatured(),
                lawyer.getDisplayOrder(),
                lawyer.getNotableCases(),
                lawyer.getCertifications(),
                lawyer.getPracticeTags()
        );
    }
}
