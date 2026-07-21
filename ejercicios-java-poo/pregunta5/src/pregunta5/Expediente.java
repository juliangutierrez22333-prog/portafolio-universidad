package pregunta5;

import java.util.Date;

public class Expediente {
    private String id;         
    private Date fechaRegistro;
    private String asunto;
    private String remitente;

    public Expediente(String id, Date fechaRegistro, String asunto, String remitente) {
        this.id = id;
        this.fechaRegistro = fechaRegistro;
        this.asunto = asunto;
        this.remitente = remitente;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public String getAsunto() { return asunto; }
    public void setAsunto(String asunto) { this.asunto = asunto; }

    public String getRemitente() { return remitente; }
    public void setRemitente(String remitente) { this.remitente = remitente; }

    public void mostrarInformacion() {
        System.out.println("Expediente N° " + id + " - Asunto: " + asunto);
    }
}
