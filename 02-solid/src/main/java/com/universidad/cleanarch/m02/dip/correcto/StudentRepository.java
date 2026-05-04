package com.universidad.cleanarch.m02.dip.correcto;

import java.util.Optional;

/**
 * ABSTRACCIÓN — Definida por la capa de alto nivel (aplicación).
 *
 * <p>Esta interfaz está en el mismo paquete que el servicio que la USA.
 * Eso es lo que "invierte" la dependencia: la infraestructura depende
 * de esta abstracción, no al revés.
 *
 * <p>El servicio de negocio define QUÉ necesita.
 * La infraestructura decide CÓMO lo implementa.
 */
public interface StudentRepository {
    Optional<String> findNameById(Long id);
}
