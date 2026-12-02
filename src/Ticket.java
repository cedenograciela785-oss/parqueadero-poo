import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Ticket de estacionamiento. Compone un Vehiculo (relación "tiene un"). */
public class Ticket {
    private static int contador = 0;

    private final int id;
    private final Vehiculo vehiculo;
    private final LocalDateTime entrada;
    private LocalDateTime salida;
    private double total;

    public Ticket(Vehiculo vehiculo) {
        this.id = ++contador;
        this.vehiculo = vehiculo;
        this.entrada = LocalDateTime.now();
    }

    public int getId() { return id; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public LocalDateTime getEntrada() { return entrada; }
    public LocalDateTime getSalida() { return salida; }
    public double getTotal() { return total; }

    /** Cierra el ticket con la hora actual. */
    public void cerrar() {
        this.salida = LocalDateTime.now();
        calcularTotal();
    }

    /** Sobrecarga: cierra el ticket simulando que pasaron N minutos. */
    public void cerrar(long minutosSimulados) {
        this.salida = entrada.plusMinutes(minutosSimulados);
        calcularTotal();
    }

    public long getMinutos() {
        LocalDateTime fin = (salida != null) ? salida : LocalDateTime.now();
        return Duration.between(entrada, fin).toMinutes();
    }

    private void calcularTotal() {
        this.total = vehiculo.calcularTarifa(getMinutos());
    }

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM HH:mm");
        return String.format("#%03d | %s | Entrada: %s", id, vehiculo, entrada.format(f));
    }
}
