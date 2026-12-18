package com.example.pdfpoc.controller;

import com.example.pdfpoc.dto.ApiResponse;
import com.example.pdfpoc.model.StudentEntity;
import com.example.pdfpoc.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentEntity>>> getAllStudents() {
        List<StudentEntity> students = studentRepository.findAll();
        if (students.isEmpty()) {
            students = List.of(
                    new StudentEntity(1L, 1L, "GR-101", "1", "Aarav", "Sharma", "आरव शर्मा", "A"),
                    new StudentEntity(1L, 1L, "GR-102", "2", "Ananya", "Verma", "अनन्या वर्मा", "A"),
                    new StudentEntity(1L, 1L, "GR-103", "3", "Rohan", "Patil", "रोहन पाटील", "A")
            );
        }
        return ResponseEntity.ok(ApiResponse.success("Students list fetched", students));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentEntity>> getStudentById(@PathVariable("id") Long id) {
        return studentRepository.findById(id)
                .map(student -> ResponseEntity.ok(ApiResponse.success("Student details fetched", student)))
                .orElseGet(() -> ResponseEntity.ok(ApiResponse.success("Student details fetched",
                        new StudentEntity(1L, 1L, "GR-" + id, id.toString(), "Student " + id, "Demo", "विद्यार्थी " + id, "A"))));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StudentEntity>> createStudent(@RequestBody StudentEntity student) {
        StudentEntity saved = studentRepository.save(student);
        return ResponseEntity.ok(ApiResponse.success("Student created successfully", saved));
    }
}
