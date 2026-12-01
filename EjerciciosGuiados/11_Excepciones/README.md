# Ejercicios Guiados – Excepciones en Java

| Carpeta | Ejercicio | Excepciones |
|---|---|---|
| `CompraSegura` | Compra segura con saldo insuficiente (Negocios Digitales) | `SaldoInsuficienteException`, `MontoInvalidoException` (desafío), `IllegalArgumentException` |
| `SprintTareas` | Sprint con límite de tareas (Software) | `CapacidadSprintException`, `TareaDuplicadaException` (desafío), `IllegalArgumentException` |
| `LecturasRango` | Lecturas fuera de rango (Automatización y Control) | `LecturaFueraRangoException`, `SensorDeshabilitadoException` (desafío), `IllegalArgumentException` |

- Las clases de dominio **no imprimen**: lanzan excepciones con `throw` y las declaran con `throws`.
- `Main` pide los datos por teclado con `Scanner` y maneja cada caso con `try-catch-finally`.
- Si escribes un texto donde va un número, se captura `NumberFormatException` y se vuelve a pedir el dato.

## Datos para probar (pruebas mínimas del documento)

- **CompraSegura:** saldo 100 y compra 40 → éxito; saldo 50 y compra 80 → saldo insuficiente; saldo -10 → dato inválido; compra 0 → monto inválido.
- **SprintTareas:** capacidad 20, tareas de 8 y 10 → permitido; luego 5 → rechazada; horas -2 → dato inválido; código repetido → tarea duplicada.
- **LecturasRango:** rango 0-100, lectura 65 → aceptada; 150 → rechazada y sigue en 65; rango 100-0 → configuración inválida; deshabilitar y registrar → sensor deshabilitado.

## Cómo ejecutar

```bash
cd CompraSegura
javac -encoding UTF-8 -d out src/comprasegura/*.java
java -cp out comprasegura.Main
```
