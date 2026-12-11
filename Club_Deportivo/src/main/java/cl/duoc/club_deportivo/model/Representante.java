package cl.duoc.club_deportivo.model;

public class Representante
{
    private int id;
    private String rut;
    private String nombre;
    private int telefono;



    public Representante(int id,String rut, String nombre, int telefono) {
        this.id = id;
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if(rut == null || rut.trim().isEmpty() || rut.trim().length() >12){
            throw new IllegalArgumentException("el rut no puede estar vacio y no puede superar los 12 caracteres");
        }
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("el nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if(telefono < 0 || telefono > 9){
            throw new IllegalArgumentException("El telefono no puede ser negativo ni superar los 9 digitos");
        }
        this.telefono = telefono;
    }
}
