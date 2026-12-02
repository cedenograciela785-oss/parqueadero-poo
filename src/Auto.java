public class Auto extends Vehiculo {
    public Auto() { super(); }
    public Auto(String placa, String propietario) { super(placa, propietario); }

    @Override
    public double getTarifaPorHora() { return 1.00; }

    @Override
    public String getTipo() { return "Auto"; }
}
