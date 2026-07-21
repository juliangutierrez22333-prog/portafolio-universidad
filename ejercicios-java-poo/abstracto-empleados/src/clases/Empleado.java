package clases;

public abstract class Empleado {
    private String dni;
    private String nombre;
    private String apellidos;
    protected int yearIngreso;

    public Empleado () {
        dni = "00000000";
        nombre = "OSCAR";
        apellidos = "BARNETT";
        yearIngreso = 2000;
    }
    public Empleado (String dni, String nombre, String apellidos, 
			int yearIngreso) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.yearIngreso = yearIngreso;
    }
    public void setDni (String dni) {
        this.dni = dni;
    }
    public String getDni () {
        return dni;
    }
    public void setNombre (String nombre) {
        this.nombre = nombre;
    }
    public String getNombre () {
        return nombre;
    }
    public void setApellidos (String apellidos) {
        this.apellidos = apellidos;
    }
    public String getApellidos () {
        return apellidos;
    }
    public void setYearIngreso (int yearIngreso) {
        this.yearIngreso = yearIngreso;
    }
    public int getYearIngreso () {
        return yearIngreso;
    }    
    public void imprimir(){
	System.out.println("DNI: " + getDni() + 
	"\nNombre y Apellidos: " + getNombre() + " " + getApellidos() + 
       "\nAnio de ingreso: " + getYearIngreso());
	}
    public String imprimir(String texto){
        return "datos de empleado";
               
    }
    abstract public double obtenerSalario();
}