package com.example.pdfpoc.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long organizationId;
    private Long standardId;
    private String grNo;
    private String rollNo;
    private String firstName;
    private String lastName;
    private String marathiName;
    private String division;
    private String fatherName;
    private String motherName;
    private String dob;
    private String gender;
    private String photoUrl;
    private String address;

    public StudentEntity() {}

    public StudentEntity(Long organizationId, Long standardId, String grNo, String rollNo, String firstName, String lastName, String marathiName, String division) {
        this.organizationId = organizationId;
        this.standardId = standardId;
        this.grNo = grNo;
        this.rollNo = rollNo;
        this.firstName = firstName;
        this.lastName = lastName;
        this.marathiName = marathiName;
        this.division = division;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getOrganizationId() { return organizationId; }
    public void setOrganizationId(Long organizationId) { this.organizationId = organizationId; }

    public Long getStandardId() { return standardId; }
    public void setStandardId(Long standardId) { this.standardId = standardId; }

    public String getGrNo() { return grNo; }
    public void setGrNo(String grNo) { this.grNo = grNo; }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getMarathiName() { return marathiName; }
    public void setMarathiName(String marathiName) { this.marathiName = marathiName; }

    public String getDivision() { return division; }
    public void setDivision(String division) { this.division = division; }

    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMotherName() { return motherName; }
    public void setMotherName(String motherName) { this.motherName = motherName; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
