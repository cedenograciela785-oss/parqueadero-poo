public class ParqueaderoLlenoException extends ParqueaderoException {
    public ParqueaderoLlenoException(int capacidad) {
        super("El parqueadero está lleno (capacidad: " + capacidad + ").");
    }
}
