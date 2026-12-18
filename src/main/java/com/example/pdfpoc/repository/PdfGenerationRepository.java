package com.example.pdfpoc.repository;

import com.example.pdfpoc.model.PdfGenerationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PdfGenerationRepository extends JpaRepository<PdfGenerationEntity, String> {
    List<PdfGenerationEntity> findByOrganizationId(Long organizationId);
    List<PdfGenerationEntity> findByTemplateType(String templateType);
}
