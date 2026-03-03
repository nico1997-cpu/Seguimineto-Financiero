import java.util.Date;

public class Gasto extends Transaccion {
    private String categoria;

    public Gasto(double monto, Date fecha, Miembro responsable, String descripcion, String categoria) {
        super(monto, fecha, responsable, descripcion);
        this.categoria = categoria;
    }

    public String getCategoria() {
        return categoria;
    }

    @Override
    public String getTipo() {
        return "Gasto";
    }

    @Override
    public String toString() {
        return getTipo() + " [" + categoria + "] $" + monto + " - " + descripcion + " por " + responsable.getNombre();
    }
}