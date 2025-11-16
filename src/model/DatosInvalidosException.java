package model;

/**
 * Excepción personalizada
 * -----------------------
 * Utilizada cuando un dato no cumple validaciones.
 */
public class DatosInvalidosException extends Exception {

    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}
