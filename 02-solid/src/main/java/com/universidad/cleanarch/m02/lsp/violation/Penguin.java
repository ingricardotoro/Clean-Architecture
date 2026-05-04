package com.universidad.cleanarch.m02.lsp.violation;

/**
 * VIOLACIÓN de LSP — Pingüino que no puede cumplir el contrato de Bird.
 *
 * <p>Un pingüino ES un pájaro (biológicamente), pero NO puede volar.
 * Al heredar de {@link Bird}, se ve obligado a "implementar" fly() de manera
 * que viola el contrato esperado: lanza una excepción.
 *
 * <p>PRUEBA de la violación: el siguiente código lanza una excepción:
 * <pre>
 *   Bird bird = new Penguin("Pingu");
 *   bird.fly();  // ← RuntimeException no esperada
 * </pre>
 *
 * <p>LSP dice: si puedo reemplazar Bird por Penguin, el programa debe seguir
 * funcionando correctamente. Aquí no funciona.
 */
public class Penguin extends Bird {

    public Penguin(String name) {
        super(name);
    }

    /**
     * PROBLEMA: El pingüino no puede volar, pero la herencia lo obliga
     * a tener este método. La única salida "honesta" es lanzar una excepción.
     * Esto rompe LSP y también ISP.
     */
    @Override
    public void fly() {
        throw new UnsupportedOperationException(
            getName() + " no puede volar. Los pingüinos no vuelan."
        );
    }

    /**
     * Los pingüinos nadan. Pero este comportamiento no está en Bird,
     * porque no todos los pájaros nadan.
     */
    public void swim() {
        System.out.println(getName() + " está nadando.");
    }
}
