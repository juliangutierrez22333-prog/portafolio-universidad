package modelo;

public abstract class Usuario {
    protected String nombre;
    protected String correo;

    public Usuario(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public abstract void realizarAccion();

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Correo: " + correo);
    }
}
