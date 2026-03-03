import java.util.Date;

public class Ingreso extends Transaccion {
    private String fuente;

    public Ingreso(double monto, Date fecha, Miembro responsable, String descripcion, String fuente) {
        super(monto, fecha, responsable, descripcion);
        this.fuente = fuente;
    }

    public String getFuente() {
        return fuente;
    }

    @Override
    public String getTipo() {
        return "Ingreso de Datos";
    }

    @Override
    public String toString() {
        return getTipo() + " [" + fuente + "] $" + monto + " - " + descripcion + " por " + responsable.getNombre();
    }
}