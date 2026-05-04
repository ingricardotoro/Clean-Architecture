package com.universidad.cleanarch.m02.lsp.correcto;

/**
 * Águila: un pájaro que vuela. Cumple el contrato de {@link FlyingBird} completamente.
 *
 * <p>Cualquier código que espere un {@link FlyingBird} puede recibir un {@code Eagle}
 * sin sorpresas. Eso es LSP.
 */
public class Eagle extends Bird implements FlyingBird {

    public Eagle(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Chillido de águila";
    }

    @Override
    public void fly() {
        System.out.println(getName() + " vuela alto sobre las montañas.");
    }
}
