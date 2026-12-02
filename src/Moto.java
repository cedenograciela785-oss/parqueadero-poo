public class Moto extends Vehiculo {
    public Moto() { super(); }
    public Moto(String placa, String propietario) { super(placa, propietario); }

    @Override
    public double getTarifaPorHora() { return 0.50; }

    @Override
    public String getTipo() { return "Moto"; }
}
