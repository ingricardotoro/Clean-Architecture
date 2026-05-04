package com.universidad.cleanarch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CAPA 4 — INFRAESTRUCTURA
 * Punto de entrada de la aplicación Spring Boot.
 *
 * <p>La clase vive en el paquete RAÍZ {@code com.universidad.cleanarch}.
 * Esto permite que @DataJpaTest y otros slices de test encuentren
 * automáticamente la configuración de Spring Boot sin configuración extra.
 *
 * <p>Para ejecutar:
 * <pre>
 *   mvn spring-boot:run -pl 10-proyecto-integrado
 * </pre>
 *
 * <p>URLs:
 * <ul>
 *   <li>API REST:    http://localhost:8080/api</li>
 *   <li>Swagger UI:  http://localhost:8080/swagger-ui.html</li>
 *   <li>Consola H2:  http://localhost:8080/h2-console</li>
 * </ul>
 */
@SpringBootApplication
public class UniversityApplication {

    public static void main(String[] args) {
        SpringApplication.run(UniversityApplication.class, args);
    }
}
