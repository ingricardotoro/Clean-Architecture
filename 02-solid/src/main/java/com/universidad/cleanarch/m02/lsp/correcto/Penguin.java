package com.universidad.cleanarch.m02.lsp.correcto;

/**
 * Pingüino: un pájaro que NO vuela pero SÍ nada.
 *
 * <p>Al NO implementar {@link FlyingBird}, el pingüino es honesto sobre sus capacidades.
 * Ningún código que espere un {@link FlyingBird} podrá recibir un {@code Penguin}
 * sin que el compilador lo impida.
 *
 * <p>COMPARACIÓN con la violación:
 * <ul>
 *   <li>Violación: Penguin.fly() lanza UnsupportedOperationException en tiempo de EJECUCIÓN</li>
 *   <li>Correcto: el compilador impide que uses un Penguin donde se espera un FlyingBird</li>
 * </ul>
 */
public class Penguin extends Bird {

    public Penguin(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Squawk";
    }

    /**
     * Los pingüinos nadan. Este comportamiento es propio de Penguin,
     * no prometido por Bird, y no rompe ningún contrato.
     */
    public void swim() {
        System.out.println(getName() + " nada elegantemente.");
    }
}
