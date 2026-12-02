/** Se lanza cuando un dato ingresado no cumple las reglas del negocio. */
public class DatoInvalidoException extends RuntimeException {
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
