package model;

/**
 * Clase Socio
 * -----------
 * Extiende Persona.
 * Implementa Validable.
 */
public class Socio extends Persona implements Validable {

    private String telefono;
    private String email;

    public Socio(String nombre, String apellido, String fechaNacimiento, String dni,
                 String telefono, String email) {
        super(nombre, apellido, fechaNacimiento, dni);
        this.telefono = telefono;
        this.email = email;
    }

    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }

    @Override
    public boolean validar() throws DatosInvalidosException {

        if (!dni.matches("\\d{6,10}"))
            throw new DatosInvalidosException("DNI inválido.");

        if (!email.contains("@"))
            throw new DatosInvalidosException("Email inválido.");

        if (telefono.isEmpty())
            throw new DatosInvalidosException("Teléfono obligatorio.");

        return true;
    }

    @Override
    public String getTipo() {
        return "Socio";
    }
}
