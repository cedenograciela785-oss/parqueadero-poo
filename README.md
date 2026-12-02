# Sistema de Gestión de Parqueadero (POO en Java)

Aplicación de consola que administra el ingreso y la salida de vehículos de un parqueadero, calcula el cobro según el tipo de vehículo y genera un reporte de recaudación.

Proyecto académico de Programación Orientada a Objetos — Tecnológico Universitario Rumiñahui.

## Cómo ejecutarlo

Requiere JDK 17 o superior.

```bash
cd src
javac -encoding UTF-8 -d ../out *.java
java -cp ../out Main
```

## Estructura

| Archivo | Rol |
|---|---|
| `Cobrable` | Interfaz con el cálculo de tarifa |
| `Vehiculo` | Clase abstracta padre |
| `Auto`, `Moto`, `Camion` | Clases hijas |
| `Ticket` | Registro de entrada y salida (compone un `Vehiculo`) |
| `Parqueadero` | Lógica del negocio, tickets activos e historial |
| `MenuParqueadero` | Menú interactivo de consola |
| `ParqueaderoException`, `ParqueaderoLlenoException`, `VehiculoNoEncontradoException`, `DatoInvalidoException` | Excepciones propias |
| `Main` | Punto de entrada |

## Tarifas

- Auto: $1.00 por hora o fracción
- Moto: $0.50 por hora o fracción
- Camión: $2.00 por hora más $0.50 por cada eje adicional a los dos primeros
- Se cobra mínimo una hora.
