package com.universidad.cleanarch.m02.lsp.correcto;

/**
 * APLICACIÓN de LSP — La clase base solo define lo que es verdad para TODOS los pájaros.
 *
 * <p>Todos los pájaros tienen nombre y pueden hacer sonido.
 * NO todos vuelan. Eso se modela en subtipos específicos.
 */
public abstract class Bird {

    private final String name;

    protected Bird(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Comportamiento común a TODOS los pájaros.
     * No incluimos fly() aquí porque violaría LSP para los no voladores.
     */
    public abstract String makeSound();
}
