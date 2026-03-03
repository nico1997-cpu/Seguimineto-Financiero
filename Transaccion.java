import java.util.Date;

public abstract class Transaccion {
    protected double monto;
    protected Date fecha;
    protected Miembro responsable;
    protected String descripcion;

    public Transaccion(double monto, Date fecha, Miembro responsable, String descripcion) {
        this.monto = monto;
        this.fecha = fecha;
        this.responsable = responsable;
        this.descripcion = descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public Miembro getResponsable() {
        return responsable;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public abstract String getTipo();
}