package com.daryaban.maritime.consultation.repository;

import com.daryaban.maritime.consultation.model.LegalConsultation;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LegalConsultationRepository extends JpaRepository<LegalConsultation, Long> {
    List<LegalConsultation> findAllByOrderByCreatedAtDesc();
    Optional<LegalConsultation> findByTrackingCodeIgnoreCase(String trackingCode);
}
