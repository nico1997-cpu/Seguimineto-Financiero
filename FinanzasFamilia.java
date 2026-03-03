import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FinanzasFamilia {
    private List<Miembro> miembros = new ArrayList<>();
    private List<Transaccion> transacciones = new ArrayList<>();

    public FinanzasFamilia() {
        // Creamos los miembros de la familia
        miembros.add(new Miembro("Mama", "Madre"));
        miembros.add(new Miembro("Nicolas", "Hijo"));

        // Datos iniciales que mencionaste (se agregan al crear el objeto)
        Miembro mama = miembros.get(0);
        Miembro nicolas = miembros.get(1);

        agregarIngreso(1900000, mama, "Ingreso mensual del parqueadero", "Parqueadero");
        agregarGasto(200000, mama, "Servicios: agua, luz, gas, internet", "Servicios");
        agregarGasto(400000, nicolas, "Mercado", "Mercado");
        agregarGasto(150000, mama, "Compras generales varias", "Compras Generales");
    }

    public List<Miembro> getMiembros() {
        return new ArrayList<>(miembros);
    }

    public void agregarIngreso(double monto, Miembro responsable, String descripcion, String fuente) {
        Ingreso i = new Ingreso(monto, new Date(), responsable, descripcion, fuente);
        transacciones.add(i);
    }

    public void agregarGasto(double monto, Miembro responsable, String descripcion, String categoria) {
        Gasto g = new Gasto(monto, new Date(), responsable, descripcion, categoria);
        transacciones.add(g);
    }

    public double calcularTotalIngresos() {
        double total = 0;
        for (Transaccion t : transacciones) {
            if (t instanceof Ingreso) {
                total += t.getMonto();
            }
        }
        return total;
    }

    public double calcularTotalGastos() {
        double total = 0;
        for (Transaccion t : transacciones) {
            if (t instanceof Gasto) {
                total += t.getMonto();
            }
        }
        return total;
    }

    public double calcularBalance() {
        return calcularTotalIngresos() - calcularTotalGastos();
    }

    public void mostrarReporte() {
        System.out.println("=== REPORTE FINANCIERO FAMILIAR ===");
        System.out.println("Miembros de la familia:");
        for (Miembro m : miembros) {
            System.out.println(" - " + m);
        }
        System.out.println("\nTotal Ingresos: $" + calcularTotalIngresos() + " COP");
        System.out.println("Total Gastos   : $" + calcularTotalGastos() + " COP");
        System.out.println("Balance        : $" + calcularBalance() + " COP");
        System.out.println("\nDetalle de transacciones:");
        for (Transaccion t : transacciones) {
            System.out.println(" - " + t);
        }
    }
}