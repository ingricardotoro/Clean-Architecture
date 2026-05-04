package com.universidad.cleanarch.adapter.out.persistence.entity;

import jakarta.persistence.*;

/** Entidad JPA para cursos. Separada de la entidad de dominio. */
@Entity
@Table(name = "courses")
public class CourseJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Column(nullable = false)
    private int maxCapacity;

    protected CourseJpaEntity() {}

    public CourseJpaEntity(Long id, String name, String description, int maxCapacity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.maxCapacity = maxCapacity;
    }

    public Long getId()           { return id; }
    public String getName()       { return name; }
    public String getDescription(){ return description; }
    public int getMaxCapacity()   { return maxCapacity; }

    public void setId(Long id)              { this.id = id; }
    public void setName(String name)        { this.name = name; }
    public void setDescription(String d)    { this.description = d; }
    public void setMaxCapacity(int capacity){ this.maxCapacity = capacity; }
}
