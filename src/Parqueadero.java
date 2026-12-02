import java.util.ArrayList;
import java.util.List;

/** Clase que administra los espacios, los tickets activos y el historial. */
public class Parqueadero {
    private final String nombre;
    private final int capacidad;
    private final List<Ticket> activos = new ArrayList<>();
    private final List<Ticket> historial = new ArrayList<>();
    private double totalRecaudado;

    public Parqueadero(String nombre, int capacidad) {
        if (capacidad <= 0) {
            throw new DatoInvalidoException("La capacidad debe ser mayor a cero.");
        }
        this.nombre = nombre;
        this.capacidad = capacidad;
    }

    public String getNombre() { return nombre; }
    public int getCapacidad() { return capacidad; }
    public int getEspaciosLibres() { return capacidad - activos.size(); }
    public double getTotalRecaudado() { return totalRecaudado; }
    public List<Ticket> getActivos() { return activos; }

    public Ticket registrarIngreso(Vehiculo vehiculo) throws ParqueaderoLlenoException {
        if (activos.size() >= capacidad) {
            throw new ParqueaderoLlenoException(capacidad);
        }
        for (Ticket t : activos) {
            if (t.getVehiculo().getPlaca().equals(vehiculo.getPlaca())) {
                throw new DatoInvalidoException("El vehículo " + vehiculo.getPlaca() + " ya está dentro del parqueadero.");
            }
        }
        Ticket ticket = new Ticket(vehiculo);
        activos.add(ticket);
        return ticket;
    }

    public Ticket buscarActivo(String placa) throws VehiculoNoEncontradoException {
        String buscada = placa.trim().toUpperCase();
        for (Ticket t : activos) {
            if (t.getVehiculo().getPlaca().equals(buscada)) {
                return t;
            }
        }
        throw new VehiculoNoEncontradoException(buscada);
    }

    /** Salida con la hora real. */
    public Ticket registrarSalida(String placa) throws VehiculoNoEncontradoException {
        Ticket ticket = buscarActivo(placa);
        ticket.cerrar();
        finalizar(ticket);
        return ticket;
    }

    /** Sobrecarga: salida simulando minutos de estadía (útil para pruebas y demostración). */
    public Ticket registrarSalida(String placa, long minutos) throws VehiculoNoEncontradoException {
        Ticket ticket = buscarActivo(placa);
        ticket.cerrar(minutos);
        finalizar(ticket);
        return ticket;
    }

    private void finalizar(Ticket ticket) {
        activos.remove(ticket);
        historial.add(ticket);
        totalRecaudado += ticket.getTotal(); // acumulador
    }

    public String generarReporte() {
        int autos = 0, motos = 0, camiones = 0; // contadores
        for (Ticket t : historial) {
            Vehiculo v = t.getVehiculo();
            if (v instanceof Auto) {
                autos++;
            } else if (v instanceof Moto) {
                motos++;
            } else if (v instanceof Camion) {
                camiones++;
            }
        }
        int atendidos = historial.size();
        double promedio = (atendidos > 0) ? totalRecaudado / atendidos : 0;

        StringBuilder sb = new StringBuilder();
        sb.append("===== REPORTE: ").append(nombre).append(" =====\n");
        sb.append("Espacios ocupados : ").append(activos.size()).append(" / ").append(capacidad).append("\n");
        sb.append("Vehículos atendidos: ").append(atendidos)
          .append(" (Autos: ").append(autos).append(", Motos: ").append(motos)
          .append(", Camiones: ").append(camiones).append(")\n");
        sb.append(String.format("Total recaudado   : $%.2f%n", totalRecaudado));
        sb.append(String.format("Promedio por ticket: $%.2f%n", promedio));
        return sb.toString();
    }
}
