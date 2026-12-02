package com.daryaban.maritime.consultation.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "legal_consultations")
public class LegalConsultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 40)
    private String trackingCode;

    @Column(nullable = false, length = 160)
    private String fullName;

    @Column(length = 200)
    private String companyName;

    @Column(nullable = false, length = 40)
    private String phoneNumber;

    @Column(nullable = false, length = 160)
    private String email;

    @Column(nullable = false, length = 160)
    private String practiceArea;

    @Column(nullable = false, length = 40)
    private String urgency = "NORMAL";

    private Long preferredLawyerId;

    @Column(length = 160)
    private String preferredLawyerName;

    @Column(nullable = false, length = 5000)
    private String question;

    @Column(length = 255)
    private String attachmentFileName;

    @Column(length = 255)
    private String attachmentStoredName;

    @Column(length = 120)
    private String attachmentContentType;

    private Long attachmentSizeBytes;

    @Column(nullable = false, length = 40)
    private String status = "PENDING";

    @Column(length = 4000)
    private String expertReply;

    @Column(length = 160)
    private String assignedExpertName;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        if (this.createdAt == null) {
            this.createdAt = now;
        }
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrackingCode() {
        return trackingCode;
    }

    public void setTrackingCode(String trackingCode) {
        this.trackingCode = trackingCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPracticeArea() {
        return practiceArea;
    }

    public void setPracticeArea(String practiceArea) {
        this.practiceArea = practiceArea;
    }

    public String getUrgency() {
        return urgency;
    }

    public void setUrgency(String urgency) {
        this.urgency = urgency;
    }

    public Long getPreferredLawyerId() {
        return preferredLawyerId;
    }

    public void setPreferredLawyerId(Long preferredLawyerId) {
        this.preferredLawyerId = preferredLawyerId;
    }

    public String getPreferredLawyerName() {
        return preferredLawyerName;
    }

    public void setPreferredLawyerName(String preferredLawyerName) {
        this.preferredLawyerName = preferredLawyerName;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAttachmentFileName() {
        return attachmentFileName;
    }

    public void setAttachmentFileName(String attachmentFileName) {
        this.attachmentFileName = attachmentFileName;
    }

    public String getAttachmentStoredName() {
        return attachmentStoredName;
    }

    public void setAttachmentStoredName(String attachmentStoredName) {
        this.attachmentStoredName = attachmentStoredName;
    }

    public String getAttachmentContentType() {
        return attachmentContentType;
    }

    public void setAttachmentContentType(String attachmentContentType) {
        this.attachmentContentType = attachmentContentType;
    }

    public Long getAttachmentSizeBytes() {
        return attachmentSizeBytes;
    }

    public void setAttachmentSizeBytes(Long attachmentSizeBytes) {
        this.attachmentSizeBytes = attachmentSizeBytes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getExpertReply() {
        return expertReply;
    }

    public void setExpertReply(String expertReply) {
        this.expertReply = expertReply;
    }

    public String getAssignedExpertName() {
        return assignedExpertName;
    }

    public void setAssignedExpertName(String assignedExpertName) {
        this.assignedExpertName = assignedExpertName;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
