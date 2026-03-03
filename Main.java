import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FinanzasFamilia familia = new FinanzasFamilia();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE FINANZAS FAMILIAR ===");
            System.out.println("1. Ver reporte completo");
            System.out.println("2. Agregar ingreso");
            System.out.println("3. Agregar gasto");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar salto de línea

            switch (opcion) {
                case 1:
                    familia.mostrarReporte();
                    break;

                case 2:
                    System.out.print("Monto del ingreso: ");
                    double montoI = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Descripción: ");
                    String descI = scanner.nextLine();
                    System.out.print("Fuente (ej: Parqueadero): ");
                    String fuente = scanner.nextLine();
                    System.out.print("Responsable (Mama o Nicolas): ");
                    String respI = scanner.nextLine().trim();
                    Miembro responsableI = respI.equalsIgnoreCase("Mama") ? familia.getMiembros().get(0) : familia.getMiembros().get(1);

                    familia.agregarIngreso(montoI, responsableI, descI, fuente);
                    System.out.println("Ingreso agregado correctamente.");
                    break;

                case 3:
                    System.out.print("Monto del gasto: ");
                    double montoG = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Descripción: ");
                    String descG = scanner.nextLine();
                    System.out.print("Categoría (ej: Servicios, Mercado): ");
                    String categoria = scanner.nextLine();
                    System.out.print("Responsable (Mama o Nicolas): ");
                    String respG = scanner.nextLine().trim();
                    Miembro responsableG = respG.equalsIgnoreCase("Mama") ? familia.getMiembros().get(0) : familia.getMiembros().get(1);

                    familia.agregarGasto(montoG, responsableG, descG, categoria);
                    System.out.println("Gasto agregado correctamente.");
                    break;

                case 4:
                    System.out.println("¡Gracias por usar el sistema!");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        scanner.close();
    }
}