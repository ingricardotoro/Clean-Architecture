package com.universidad.cleanarch.m02.lsp.correcto;

/**
 * Subconjunto de pájaros que SÍ pueden volar.
 *
 * <p>Solo los pájaros que implementan esta interfaz prometen poder volar.
 * El pingüino no implementará esta interfaz, y no habrá sorpresas.
 */
public interface FlyingBird {
    void fly();
}
