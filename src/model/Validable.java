package model;

/**
 * Interfaz Validable
 * ------------------
 * Obliga a las clases a definir su método de validación.
 * Demuestra polimorfismo.
 */
public interface Validable {
    boolean validar() throws DatosInvalidosException;
}
