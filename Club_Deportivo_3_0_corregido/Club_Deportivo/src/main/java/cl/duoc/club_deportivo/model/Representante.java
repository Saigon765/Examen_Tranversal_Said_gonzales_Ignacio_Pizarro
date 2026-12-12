package cl.duoc.club_deportivo.model;

public class Representante
{
    private int id;
    private String rut;
    private String nombre;
    private String telefono;

    public Representante(int id, String rut, String nombre, String telefono) {
        setId(id);
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank() || rut.trim().length() > 12) {
            throw new IllegalArgumentException("El RUT no puede estar vacío ni superar los 12 caracteres.");
        }
        this.rut = rut.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        if (nombre.trim().length() > 80) {
            throw new IllegalArgumentException("El nombre no puede superar los 80 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.trim().matches("\\d{9}")) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 9 dígitos numéricos.");
        }
        this.telefono = telefono.trim();
    }

    /** Lo usan los ComboBox para mostrar al representante. */
    @Override
    public String toString() {
        return nombre + " (" + rut + ")";
    }
}
