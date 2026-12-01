# Ejercicios Guiados – Excepciones en Java

| Carpeta | Ejercicio | Excepciones |
|---|---|---|
| `CompraSegura` | Compra segura con saldo insuficiente (Negocios Digitales) | `SaldoInsuficienteException`, `MontoInvalidoException` (desafío), `IllegalArgumentException` |
| `SprintTareas` | Sprint con límite de tareas (Software) | `CapacidadSprintException`, `TareaDuplicadaException` (desafío), `IllegalArgumentException` |
| `LecturasRango` | Lecturas fuera de rango (Automatización y Control) | `LecturaFueraRangoException`, `SensorDeshabilitadoException` (desafío), `IllegalArgumentException` |

- Las clases de dominio **no imprimen**: lanzan excepciones con `throw` y las declaran con `throws`.
- `Main` maneja cada caso con `try-catch-finally` y ejecuta todas las pruebas mínimas del documento.

## Cómo ejecutar

```bash
cd CompraSegura
javac -encoding UTF-8 -d out src/comprasegura/*.java
java -cp out comprasegura.Main
```
