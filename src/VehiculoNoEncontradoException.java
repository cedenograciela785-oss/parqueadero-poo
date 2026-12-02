public class VehiculoNoEncontradoException extends ParqueaderoException {
    public VehiculoNoEncontradoException(String placa) {
        super("No existe un vehículo estacionado con la placa " + placa + ".");
    }
}
