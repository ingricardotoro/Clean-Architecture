package com.universidad.cleanarch.adapter.out.persistence.entity;

import jakarta.persistence.*;

/**
 * CAPA 3 — ADAPTADOR DE PERSISTENCIA
 * Entidad JPA para estudiantes. Separada de la entidad de dominio.
 *
 * <p>Esta clase existe solo para hablar con JPA/Hibernate.
 * La entidad de dominio {@link com.universidad.cleanarch.domain.model.Student}
 * no tiene estas anotaciones.
 */
@Entity
@Table(name = "students")
public class StudentJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private double gpa;

    // Constructor vacío requerido por JPA
    protected StudentJpaEntity() {}

    public StudentJpaEntity(Long id, String name, String email, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.gpa = gpa;
    }

    public Long getId()     { return id; }
    public String getName() { return name; }
    public String getEmail(){ return email; }
    public double getGpa()  { return gpa; }

    public void setId(Long id)       { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email){ this.email = email; }
    public void setGpa(double gpa)   { this.gpa = gpa; }
}
