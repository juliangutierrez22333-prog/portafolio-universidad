package app;

import clases.EmpAsalariado;
import clases.EmpComision;
import clases.Empleado;

class PruebaEmpleado{
    public static void main(String[] args){
        // VECTOR DE OBJETOS Empleado
        Empleado empleados[] = new Empleado[4];
        // EMPLEADO ASALARIADO
        EmpAsalariado asal1 = new EmpAsalariado("12345678", "Julio", 
                "Noriega", 2010, 1225);
        empleados[0] = asal1;
        //EMPLEADO POR COMISIÓN
        EmpComision ecom1 = new EmpComision("24680246", "Ana", "Jara", 
                2012, 182, 7.10);
        empleados[1] = ecom1;
        
        //CREA OBJETO EMPLEADO POR COMISION
        EmpComision ecom2 = new EmpComision();                
        ecom2.setDni("13579135");
        ecom2.setNombre("Ronald");
        ecom2.setApellidos("Vera");
        ecom2.setYearIngreso(2012);
        ecom2.setClientesCaptados(81);
        ecom2.setMontoPorCliente(8.90);
        empleados[2] = ecom2;
        
        //CREA OBJETO EMPLEADO ASALARIADO
        EmpAsalariado asal2 = new EmpAsalariado();
        asal2.setDni("12354679");
        asal2.setNombre("Blanca");
        asal2.setApellidos("Yaya");
        asal2.setYearIngreso(2014);
        asal2.setSalarioBase(1555);
        empleados[3] = asal2;
        
        // OBTIENE SUELDO MAYOR DE LOS EMPLEADOS
        sueldoMayor(empleados);
        // OBTIENE LOS EMPLEADOS
        mostrarTodos(empleados);
    }
    //METODOS FUNCIONALES
    public static void sueldoMayor(Empleado empleados[]){
        int empMayor = 0; double salarioMayor = 0;
        for (int i = 0; i < empleados.length; i++){
            try{
                if (empleados[i].obtenerSalario() > salarioMayor){
                    empMayor = i;
                    salarioMayor = empleados[i].obtenerSalario();
                }
            }catch(Exception e){
                System.out.print(empleados[i].getNombre() + " " + empleados[i].getApellidos() + ": ");
                System.out.println(e.getMessage());
            }
        }
        System.out.printf("\nEl empleado con mayor salario es " 
                + empleados[empMayor].getNombre()+" "+empleados[empMayor].getApellidos() + 
                " con salario %.2f\n", salarioMayor);
        System.out.println();
    }
    
    public static void mostrarTodos(Empleado empleados[]){
        System.out.println("___Todos los empleados:____\n");
        for (int i = 0; i < empleados.length; i++){
            empleados[i].imprimir();            
        }
    }
}

