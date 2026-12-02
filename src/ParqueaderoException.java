/** Excepción base (verificada) para errores propios de la operación del parqueadero. */
public class ParqueaderoException extends Exception {
    public ParqueaderoException(String mensaje) {
        super(mensaje);
    }
}
