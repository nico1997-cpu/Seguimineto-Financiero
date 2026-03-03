import java.util.ArrayList;
import java.util.List;

public class FinanzasFamilia {
    private List<Miembro> miembros = new ArrayList<>();

    public FinanzasFamilia() {
        miembros.add(new Miembro("Mama", "Madre"));
        miembros.add(new Miembro("Nicolas", "Hijo"));
    }

    public List<Miembro> getMiembros() {
        return new ArrayList<>(miembros);
    }

    public void mostrarRoles() {
        System.out.println("=== ROLES FAMILIARES ===");
        for (Miembro m : miembros) {
            System.out.println(" - " + m);
        }
    }
}
