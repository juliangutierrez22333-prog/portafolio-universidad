package Aplicación;


import java.util.Date;
import pregunta5.ExpedienteQueja;
import pregunta5.ExpedienteTransparencia;


public class Principal {
    public static void main(String[] args) {
 
        ExpedienteTransparencia et = new ExpedienteTransparencia(
            "001", new Date(), "Solicitud de acceso", "Ciudadano A", 10, 0.50
        );


        ExpedienteQueja eq = new ExpedienteQueja(
            "002", new Date(), "Demora en atención", "Ciudadano B", new Date(System.currentTimeMillis() + 7*24*60*60*1000)
        );

   
        et.mostrarInformacion();
        System.out.println();
        eq.mostrarInformacion();
    }
}
