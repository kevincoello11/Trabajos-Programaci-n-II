# Ejercicios Guiados – Polimorfismo y Clases Abstractas

| Carpeta | Ejercicio | Clase abstracta | Subclases |
|---|---|---|---|
| `ProcesamientoPagos` | Procesamiento polimórfico de métodos de pago (Negocios Digitales) | `MetodoPago` | `TarjetaCredito`, `TransferenciaBancaria`, `BilleteraDigital` |
| `Notificaciones` | Sistema polimórfico de notificaciones (Software) | `Notificacion` | `NotificacionEmail`, `NotificacionSMS`, `NotificacionPush` |
| `DispositivosPolimorficos` | Operación polimórfica de dispositivos industriales (Automatización) | `DispositivoIndustrial` | `SensorIndustrial`, `ActuadorIndustrial`, `ControladorIndustrial` |

- La colección (`ArrayList`) siempre usa el **tipo abstracto**, y las clases de gestión llaman al mismo método sin preguntar el tipo (sin `instanceof`).
- Los datos se ingresan por teclado con `Scanner` mediante un menú; si escribes letras donde va un número, se vuelve a pedir.
- Incluye los desafíos: `obtenerMetodoMenorComision()`, `contarNotificaciones()` / `previsualizarTodas()` y `obtenerMayorConsumo()`.

## Datos para probar (pruebas mínimas del documento)

- **ProcesamientoPagos:** tarjeta 3 %, transferencia tarifa fija 1.50 y billetera 1.2 %; monto 100 → comisiones 3.00, 1.50 y 1.20 (total 5.70).
- **Notificaciones:** un Email, un SMS y una Push; "Enviar todas" muestra un formato distinto para cada canal.
- **DispositivosPolimorficos:** un sensor, un actuador y un controlador; el consumo total es la suma de los consumos de cada uno.

## Cómo ejecutar

```bash
cd ProcesamientoPagos
javac -encoding UTF-8 -d out src/procesamientopagos/*.java
java -cp out procesamientopagos.Main
```
