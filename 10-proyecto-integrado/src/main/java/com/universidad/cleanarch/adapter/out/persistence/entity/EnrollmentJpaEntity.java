package com.universidad.cleanarch.adapter.out.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/** Entidad JPA para inscripciones. */
@Entity
@Table(name = "enrollments")
public class EnrollmentJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long studentId;

    @Column(nullable = false)
    private Long courseId;

    @Column(nullable = false)
    private LocalDate enrollmentDate;

    @Column(nullable = false)
    private String status;

    protected EnrollmentJpaEntity() {}

    public EnrollmentJpaEntity(Long id, Long studentId, Long courseId, LocalDate date, String status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = date;
        this.status = status;
    }

    public Long getId()               { return id; }
    public Long getStudentId()        { return studentId; }
    public Long getCourseId()         { return courseId; }
    public LocalDate getEnrollmentDate(){ return enrollmentDate; }
    public String getStatus()         { return status; }

    public void setId(Long id)                  { this.id = id; }
    public void setStudentId(Long studentId)    { this.studentId = studentId; }
    public void setCourseId(Long courseId)      { this.courseId = courseId; }
    public void setEnrollmentDate(LocalDate d)  { this.enrollmentDate = d; }
    public void setStatus(String status)        { this.status = status; }
}
