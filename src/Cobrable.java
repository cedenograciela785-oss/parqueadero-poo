/** Interfaz: todo elemento que genera un cobro debe saber calcular su tarifa. */
public interface Cobrable {
    double calcularTarifa(long minutos);
    String getDescripcionTarifa();
}
