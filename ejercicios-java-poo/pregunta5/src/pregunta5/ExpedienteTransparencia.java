package pregunta5;

import pregunta5.Expediente;
import java.util.Date;

public class ExpedienteTransparencia extends Expediente {
    private int cantidadFolios;
    private double costoPorFolio;

    public ExpedienteTransparencia(String id, Date fechaRegistro, String asunto, String remitente, int cantidadFolios, double costoPorFolio) {
        super(id, fechaRegistro, asunto, remitente);
        this.cantidadFolios = cantidadFolios;
        this.costoPorFolio = costoPorFolio;
    }

    public double calcularCostoTotal() {
        return cantidadFolios * costoPorFolio;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Ley de Transparencia - Folios: " + cantidadFolios + " - Costo total: S/ " + calcularCostoTotal());
    }
}
