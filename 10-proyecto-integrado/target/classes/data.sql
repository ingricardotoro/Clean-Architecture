-- ============================================================
-- DATOS DE EJEMPLO PARA UniversityMS
-- Se cargan automáticamente al iniciar la aplicación
-- ============================================================

-- Estudiantes de ejemplo
INSERT INTO students (name, email, gpa) VALUES ('Ana García', 'ana.garcia@universidad.edu', 3.8);
INSERT INTO students (name, email, gpa) VALUES ('Carlos López', 'carlos.lopez@universidad.edu', 2.7);
INSERT INTO students (name, email, gpa) VALUES ('María Rodríguez', 'maria.rodriguez@universidad.edu', 3.5);
INSERT INTO students (name, email, gpa) VALUES ('Juan Martínez', 'juan.martinez@universidad.edu', 2.0);
INSERT INTO students (name, email, gpa) VALUES ('Laura Sánchez', 'laura.sanchez@universidad.edu', 3.9);

-- Cursos de ejemplo
INSERT INTO courses (name, description, max_capacity) VALUES
    ('Arquitectura de Software', 'Principios de diseño de sistemas: Clean Architecture, DDD, patrones', 30);
INSERT INTO courses (name, description, max_capacity) VALUES
    ('Patrones de Diseño', 'Patrones GoF: Creacionales, Estructurales y de Comportamiento', 25);
INSERT INTO courses (name, description, max_capacity) VALUES
    ('Testing de Software', 'TDD, BDD, pirámide de tests, estrategias de calidad', 20);
INSERT INTO courses (name, description, max_capacity) VALUES
    ('Java Avanzado', 'Java 21: records, sealed classes, pattern matching, virtual threads', 35);
INSERT INTO courses (name, description, max_capacity) VALUES
    ('Spring Boot 3', 'Desarrollo de APIs REST con Spring Boot 3 y Java 21', 30);

-- Inscripciones de ejemplo
INSERT INTO enrollments (student_id, course_id, enrollment_date, status) VALUES (1, 1, '2024-03-01', 'ACTIVE');
INSERT INTO enrollments (student_id, course_id, enrollment_date, status) VALUES (1, 2, '2024-03-01', 'ACTIVE');
INSERT INTO enrollments (student_id, course_id, enrollment_date, status) VALUES (2, 1, '2024-03-02', 'ACTIVE');
INSERT INTO enrollments (student_id, course_id, enrollment_date, status) VALUES (3, 3, '2024-03-03', 'ACTIVE');
INSERT INTO enrollments (student_id, course_id, enrollment_date, status) VALUES (5, 4, '2024-03-04', 'ACTIVE');
