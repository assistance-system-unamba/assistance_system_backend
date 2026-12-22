package system.assistance.modules.attendance.domain.model;

import system.assistance.modules.attendance.infrastructure.out.persistence.entity.enums.StudentState;

import java.time.LocalDateTime;
import java.util.UUID;

public class Student {

    private UUID id;
    private String career;
    private String faculty;
    private StudentState state;
    private String email;
    private String code;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Student(){}

    public Student(
        UUID id,
        String career,
        String faculty,
        StudentState state,
        String email,
        String code,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        this.id = id;
        this.career = career;
        this.faculty = faculty;
        this.state = state;
        this.email = email;
        this.code = code;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCareer() {
        return career;
    }

    public void setCareer(String career) {
        this.career = career;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public StudentState getState() {
        return state;
    }

    public void setState(StudentState state) {
        this.state = state;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
