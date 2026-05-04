package com.universidad.cleanarch.m02.lsp.violation;

/**
 * VIOLACIÓN de LSP — La jerarquía Bird-Penguin rompe el contrato.
 *
 * <p>El contrato de {@code Bird} implica que todos los pájaros pueden volar.
 * Sin embargo, {@link Penguin} extiende {@code Bird} pero no puede volar,
 * lo que rompe la sustitución de Liskov.
 *
 * <p>CONSECUENCIA: Cualquier código que use {@code Bird} y llame a {@code fly()}
 * se romperá en tiempo de ejecución si recibe un {@code Penguin}.
 *
 * @see com.universidad.cleanarch.m02.lsp.correcto Versión con LSP aplicado
 */
public class Bird {

    private String name;

    public Bird(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * El contrato implícito: todos los Bird pueden volar.
     * PROBLEMA: Esto no es verdad para todos los pájaros.
     */
    public void fly() {
        System.out.println(name + " está volando.");
    }
}
