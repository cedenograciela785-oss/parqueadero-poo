/** Clase abstracta padre de todos los tipos de vehículo. */
public abstract class Vehiculo implements Cobrable {
    private String placa;
    private String propietario;

    // Constructor sin parámetros
    public Vehiculo() {
        this.placa = "SIN-PLACA";
        this.propietario = "Desconocido";
    }

    // Constructor con parámetros
    public Vehiculo(String placa, String propietario) {
        setPlaca(placa);
        setPropietario(propietario);
    }

    public String getPlaca() { return placa; }
    public String getPropietario() { return propietario; }

    public void setPlaca(String placa) {
        if (placa == null || !placa.toUpperCase().matches("[A-Z]{3}-?\\d{3,4}")) {
            throw new DatoInvalidoException("Placa inválida. Formato esperado: ABC-1234.");
        }
        this.placa = placa.toUpperCase();
    }

    public void setPropietario(String propietario) {
        if (propietario == null || propietario.trim().length() < 3) {
            throw new DatoInvalidoException("El nombre del propietario debe tener al menos 3 caracteres.");
        }
        this.propietario = propietario.trim();
    }

    // Métodos abstractos: cada hijo define su propio comportamiento
    public abstract double getTarifaPorHora();
    public abstract String getTipo();

    /** Cobro por hora o fracción; mínimo una hora. */
    @Override
    public double calcularTarifa(long minutos) {
        long horas = (long) Math.ceil(minutos / 60.0);
        if (horas < 1) {
            horas = 1;
        }
        return horas * getTarifaPorHora();
    }

    /** Sobrecarga: aplica 20 % de descuento si el cliente es abonado. */
    public double calcularTarifa(long minutos, boolean abonado) {
        double total = calcularTarifa(minutos);
        return abonado ? total * 0.80 : total;
    }

    @Override
    public String getDescripcionTarifa() {
        return String.format("$%.2f por hora o fracción", getTarifaPorHora());
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-10s | %s", placa, getTipo(), propietario);
    }
}
