package com.daryaban.maritime.document.repository;

import com.daryaban.maritime.document.model.LegalDocument;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LegalDocumentRepository extends JpaRepository<LegalDocument, Long> {
    List<LegalDocument> findAllByOrderByFeaturedDescUploadedAtDesc();
}
