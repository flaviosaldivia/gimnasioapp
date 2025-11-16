package model;

/**
 * Clase Entrenador
 * ----------------
 * Extiende Persona → demuestra HERENCIA.
 * Implementa Validable → reutilización de métodos y polimorfismo.
 */
public class Entrenador extends Persona implements Validable {

    private String especializacion;
    private String email;

    public Entrenador(String nombre, String apellido, String fechaNacimiento, String dni,
                      String especializacion, String email) {
        super(nombre, apellido, fechaNacimiento, dni); // constructor padre
        this.especializacion = especializacion;
        this.email = email;
    }

    public String getEspecializacion() { return especializacion; }
    public String getEmail() { return email; }

    @Override
    public boolean validar() throws DatosInvalidosException {

        if (nombre.isEmpty() || apellido.isEmpty())
            throw new DatosInvalidosException("Nombre y apellido no pueden estar vacíos.");

        if (!dni.matches("\\d{6,10}"))
            throw new DatosInvalidosException("DNI inválido (solo números).");

        if (!email.contains("@"))
            throw new DatosInvalidosException("Email inválido.");

        return true;
    }

    @Override
    public String getTipo() {
        return "Entrenador";
    }
}
