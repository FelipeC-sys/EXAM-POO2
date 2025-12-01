public class Envio {

    /* ATRIBUTOS */
    private String codigo;
    private String destinatario;
    private double costoBase;

/* CONSTRUCTOR */
    public Envio(String codigo, String destinatario, double costoBase) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.costoBase = costoBase;
    }

    /* GET */
    public double getCostoBase() {
        return costoBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDestinatario() {
        return destinatario;
    }

    /* SET */
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    /*SOBREESC */
    public String obtenerDetalles() {
        return " Código: " + codigo + " Destinatario: " + destinatario + " Costo Base: " + costoBase;
    }

    public double calcularCostoTotal() {
        return costoBase;
    }
}
