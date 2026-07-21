package pregunta5;

import pregunta5.Expediente;
import java.util.Date;

public class ExpedienteQueja extends Expediente {
    private Date fechaMaxAtencion;

    public ExpedienteQueja(String id, Date fechaRegistro, String asunto, String remitente, Date fechaMaxAtencion) {
        super(id, fechaRegistro, asunto, remitente);
        this.fechaMaxAtencion = fechaMaxAtencion;
    }

    public Date getFechaMaxAtencion() {
        return fechaMaxAtencion;
    }

    public void setFechaMaxAtencion(Date fechaMaxAtencion) {
        this.fechaMaxAtencion = fechaMaxAtencion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Queja - Fecha máxima de atención: " + fechaMaxAtencion);
    }
}
