package com.daryaban.maritime.lawyer.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lawyers")
public class Lawyer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 160)
    private String fullName;

    @Column(length = 160)
    private String englishName;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 200)
    private String specialization;

    @Column(length = 160)
    private String barLicenseNumber;

    @Column(nullable = false)
    private Integer yearsOfExperience;

    @Column(length = 400)
    private String profileImageUrl;

    @Column(nullable = false, length = 600)
    private String shortBio;

    @Column(nullable = false, length = 4000)
    private String fullBiography;

    @Column(nullable = false, length = 1000)
    private String education;

    @Column(length = 300)
    private String languages;

    @Column(length = 500)
    private String jurisdictions;

    @Column(length = 160)
    private String email;

    @Column(length = 60)
    private String phoneExtension;

    @Column(nullable = false)
    private Boolean featured = Boolean.TRUE;

    @Column(nullable = false)
    private Integer displayOrder = 1;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "lawyer_notable_cases", joinColumns = @JoinColumn(name = "lawyer_id"))
    @Column(name = "case_summary", length = 600)
    private List<String> notableCases = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "lawyer_certifications", joinColumns = @JoinColumn(name = "lawyer_id"))
    @Column(name = "certification", length = 300)
    private List<String> certifications = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "lawyer_practice_tags", joinColumns = @JoinColumn(name = "lawyer_id"))
    @Column(name = "tag", length = 100)
    private List<String> practiceTags = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getBarLicenseNumber() {
        return barLicenseNumber;
    }

    public void setBarLicenseNumber(String barLicenseNumber) {
        this.barLicenseNumber = barLicenseNumber;
    }

    public Integer getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Integer yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public String getShortBio() {
        return shortBio;
    }

    public void setShortBio(String shortBio) {
        this.shortBio = shortBio;
    }

    public String getFullBiography() {
        return fullBiography;
    }

    public void setFullBiography(String fullBiography) {
        this.fullBiography = fullBiography;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getLanguages() {
        return languages;
    }

    public void setLanguages(String languages) {
        this.languages = languages;
    }

    public String getJurisdictions() {
        return jurisdictions;
    }

    public void setJurisdictions(String jurisdictions) {
        this.jurisdictions = jurisdictions;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneExtension() {
        return phoneExtension;
    }

    public void setPhoneExtension(String phoneExtension) {
        this.phoneExtension = phoneExtension;
    }

    public Boolean getFeatured() {
        return featured;
    }

    public void setFeatured(Boolean featured) {
        this.featured = featured;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public List<String> getNotableCases() {
        return notableCases;
    }

    public void setNotableCases(List<String> notableCases) {
        this.notableCases = notableCases == null ? new ArrayList<>() : new ArrayList<>(notableCases);
    }

    public List<String> getCertifications() {
        return certifications;
    }

    public void setCertifications(List<String> certifications) {
        this.certifications = certifications == null ? new ArrayList<>() : new ArrayList<>(certifications);
    }

    public List<String> getPracticeTags() {
        return practiceTags;
    }

    public void setPracticeTags(List<String> practiceTags) {
        this.practiceTags = practiceTags == null ? new ArrayList<>() : new ArrayList<>(practiceTags);
    }
}
