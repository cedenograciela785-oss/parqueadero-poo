public class Camion extends Vehiculo {
    private int ejes;

    public Camion() {
        super();
        this.ejes = 2;
    }

    public Camion(String placa, String propietario, int ejes) {
        super(placa, propietario);
        setEjes(ejes);
    }

    public int getEjes() { return ejes; }

    public void setEjes(int ejes) {
        if (ejes < 2 || ejes > 6) {
            throw new DatoInvalidoException("Un camión debe tener entre 2 y 6 ejes.");
        }
        this.ejes = ejes;
    }

    /** Tarifa base de $2.00 más $0.50 por cada eje adicional a los dos primeros. */
    @Override
    public double getTarifaPorHora() { return 2.00 + 0.50 * (ejes - 2); }

    @Override
    public String getTipo() { return "Camión"; }

    @Override
    public String toString() { return super.toString() + " (" + ejes + " ejes)"; }
}
