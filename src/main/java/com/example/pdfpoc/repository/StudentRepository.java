package com.example.pdfpoc.repository;

import com.example.pdfpoc.model.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    List<StudentEntity> findByStandardId(Long standardId);
    List<StudentEntity> findByOrganizationId(Long organizationId);
}
