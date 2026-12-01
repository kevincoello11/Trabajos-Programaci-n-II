# Ejercicios Guiados – Programación II

18 ejercicios en Java (3 por cada documento). En todos, las clases del problema **no imprimen**: retornan valores o `String`, y solo `Main` imprime.

| Carpeta | Ejercicio | Conceptos |
|---|---|---|
| `01_Arreglos/CatalogoDigital` | Análisis de un catálogo digital (Negocios Digitales) | Arreglo de objetos + asociación |
| `01_Arreglos/ModulosProyecto` | Análisis de módulos de un proyecto (Software) | Arreglo de objetos + asociación |
| `01_Arreglos/PanelSensores` | Panel de monitoreo de sensores (Automatización) | Arreglo de objetos + asociación |
| `03_ArrayList/CarritoCompras` | Carrito de compras (Negocios Digitales) | ArrayList + composición |
| `03_ArrayList/ProyectoDesarrolladores` | Proyecto y desarrolladores (Software) | ArrayList + agregación |
| `03_ArrayList/SistemaControlSensores` | Sistema de control y sensores (Automatización) | ArrayList + agregación |
| `05_Herencia/MetodosPago` | Métodos de pago (Negocios Digitales) | Herencia, `@Override`, asociación |
| `05_Herencia/UsuariosSistema` | Usuarios del sistema (Software) | Herencia, polimorfismo, agregación |
| `05_Herencia/DispositivosIndustriales` | Dispositivos industriales (Automatización) | Herencia, polimorfismo, agregación |
| `RelacionesColecciones/Ej1_GestionVehiculos` | Gestión de vehículos | Herencia + asociación + ArrayList |
| `RelacionesColecciones/Ej2_CatalogoProductos` | Catálogo de productos | Agregación + ArrayList |
| `RelacionesColecciones/Ej3_SistemaCursos` | Sistema de cursos | Composición + ArrayList |
| `07_Polimorfismo/ProcesamientoPagos` | Procesamiento polimórfico de pagos (Negocios Digitales) | Clase abstracta + polimorfismo |
| `07_Polimorfismo/Notificaciones` | Sistema polimórfico de notificaciones (Software) | Clase abstracta + polimorfismo |
| `07_Polimorfismo/DispositivosPolimorficos` | Dispositivos industriales polimórficos (Automatización) | Clase abstracta + polimorfismo |
| `11_Excepciones/CompraSegura` | Compra segura con saldo insuficiente (Negocios Digitales) | Excepciones personalizadas, try-catch-finally |
| `11_Excepciones/SprintTareas` | Sprint con límite de tareas (Software) | Excepciones personalizadas, throw/throws |
| `11_Excepciones/LecturasRango` | Lecturas fuera de rango (Automatización) | Excepciones personalizadas, estado consistente |

Cada ejercicio incluye también el **desafío adicional** del documento cuando lo tiene.

## Cómo ejecutar

Cada carpeta tiene su código en `src/<paquete>/`. Por ejemplo:

```bash
cd 01_Arreglos/CatalogoDigital
javac -encoding UTF-8 -d out src/catalogodigital/*.java
java -cp out catalogodigital.Main
```

También se pueden abrir en NetBeans/IntelliJ creando un proyecto y copiando la carpeta del paquete dentro de `src`.
