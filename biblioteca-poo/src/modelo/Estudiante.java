package modelo;

public class Estudiante extends Usuario {
    private int creditosMatriculados;

    public Estudiante(String nombre, String correo, int creditosMatriculados) {
        super(nombre, correo);
        this.creditosMatriculados = creditosMatriculados;
    }

    @Override
    public void realizarAccion() {
        System.out.println(nombre + " está solicitando préstamo de libros como estudiante.");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Créditos matriculados: " + creditosMatriculados);
    }
}
