package model;

/**
 * Clase abstracta Persona
 * -----------------------
 * Representa atributos comunes entre Socio y Entrenador.
 * Cumple con Abstracción y Herencia.
 */
public abstract class Persona {

    protected String nombre;
    protected String apellido;
    protected String fechaNacimiento;
    protected String dni;

    public Persona(String nombre, String apellido, String fechaNacimiento, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.dni = dni;
    }

    // Métodos getters (encapsulamiento)
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public String getDni() { return dni; }

    /**
     * Método abstracto que deberá implementar cada clase hija.
     * Demuestra polimorfismo.
     */
    public abstract String getTipo();
}
