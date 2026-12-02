public class Main {
    public static void main(String[] args) {
        Parqueadero parqueadero = new Parqueadero("Parqueadero Central", 3);
        new MenuParqueadero(parqueadero).iniciar();
    }
}
