import java.util.Scanner;

/** Interfaz de consola del sistema. */
public class MenuParqueadero {
    private final Parqueadero parqueadero;
    private final Scanner scanner = new Scanner(System.in);

    public MenuParqueadero(Parqueadero parqueadero) {
        this.parqueadero = parqueadero;
    }

    public void iniciar() {
        int opcion = -1;
        try {
            do {
                mostrarMenu();
                try {
                    opcion = leerEntero("Seleccione una opción: ");
                    switch (opcion) {
                        case 1: ingresarVehiculo(); break;
                        case 2: retirarVehiculo(); break;
                        case 3: listarEstacionados(); break;
                        case 4: buscarVehiculo(); break;
                        case 5: System.out.println(parqueadero.generarReporte()); break;
                        case 0: System.out.println("Cerrando el sistema..."); break;
                        default: System.out.println("Opción no válida. Intente de nuevo.");
                    }
                } catch (DatoInvalidoException | ParqueaderoException e) {
                    System.out.println("[Error] " + e.getMessage());
                } finally {
                    if (opcion != 0) {
                        System.out.println("----------------------------------------");
                    }
                }
            } while (opcion != 0);
        } finally {
            scanner.close();
        }
    }

    private void mostrarMenu() {
        System.out.println("\n===== " + parqueadero.getNombre().toUpperCase() + " =====");
        System.out.println("Espacios libres: " + parqueadero.getEspaciosLibres());
        System.out.println("1. Registrar ingreso");
        System.out.println("2. Registrar salida");
        System.out.println("3. Listar vehículos estacionados");
        System.out.println("4. Buscar por placa");
        System.out.println("5. Reporte de recaudación");
        System.out.println("0. Salir");
    }

    private void ingresarVehiculo() throws ParqueaderoException {
        System.out.println("Tipo: 1) Auto  2) Moto  3) Camión");
        int tipo = leerEntero("Tipo de vehículo: ");
        String placa = leerTexto("Placa (ej. GBA-1234): ");
        String propietario = leerTexto("Propietario: ");

        Vehiculo vehiculo;
        switch (tipo) {
            case 1: vehiculo = new Auto(placa, propietario); break;
            case 2: vehiculo = new Moto(placa, propietario); break;
            case 3:
                int ejes = leerEntero("Número de ejes (2-6): ");
                vehiculo = new Camion(placa, propietario, ejes);
                break;
            default:
                throw new DatoInvalidoException("Tipo de vehículo no válido.");
        }
        Ticket ticket = parqueadero.registrarIngreso(vehiculo);
        System.out.println("Ingreso registrado -> " + ticket);
        System.out.println("Tarifa: " + vehiculo.getDescripcionTarifa());
    }

    private void retirarVehiculo() throws ParqueaderoException {
        String placa = leerTexto("Placa del vehículo que sale: ");
        String respuesta = leerTexto("¿Simular minutos de estadía? (s/n): ");
        Ticket ticket;
        if (respuesta.equalsIgnoreCase("s")) {
            long minutos = leerEntero("Minutos de estadía: ");
            if (minutos < 0) {
                throw new DatoInvalidoException("Los minutos no pueden ser negativos.");
            }
            ticket = parqueadero.registrarSalida(placa, minutos);
        } else {
            ticket = parqueadero.registrarSalida(placa);
        }
        System.out.println("Salida registrada -> " + ticket.getVehiculo());
        System.out.println("Tiempo: " + ticket.getMinutos() + " min");
        System.out.printf("Total a pagar: $%.2f%n", ticket.getTotal());
    }

    private void listarEstacionados() {
        if (parqueadero.getActivos().isEmpty()) {
            System.out.println("No hay vehículos estacionados.");
            return;
        }
        for (int i = 0; i < parqueadero.getActivos().size(); i++) {
            System.out.println((i + 1) + ". " + parqueadero.getActivos().get(i));
        }
    }

    private void buscarVehiculo() throws ParqueaderoException {
        String placa = leerTexto("Placa a buscar: ");
        Ticket t = parqueadero.buscarActivo(placa);
        System.out.println(t);
        System.out.printf("Tiempo transcurrido: %d min | Cobro parcial: $%.2f%n",
                t.getMinutos(), t.getVehiculo().calcularTarifa(t.getMinutos()));
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero.");
            }
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
}
