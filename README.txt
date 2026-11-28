PROYECTO GESTION GASOLINERA

Proyecto de Programación 2 hecho en Java con ventanas Swing y NetBeans.
Todavía está en desarrollo.

Para abrirlo
- Usar JDK 26 o posterior.
- En NetBeans, ir a Archivo > Abrir proyecto y elegir esta carpeta.
- Limpiar y construir el proyecto, y luego ejecutarlo.
- La clase principal es gasolinera.Gasolinera.

Lo que ya funciona
- El menú abre Ventas, Tanques y Reportes.
- En Ventas se puede calcular el total para Regular, Superior y Diesel.
- Las cantidades se manejan en galones y el precio es por galón.
- Los números aceptan punto o coma decimal, sin separadores de miles.
- Los campos vacíos o con valores inválidos muestran un mensaje.
- Se pueden registrar varios tanques y verlos en la misma pantalla.
- Los códigos de tanque no se pueden repetir.
- Los tanques siguen ahí al regresar al menú y cambiar de ventana.

Ojo con los datos
Los tanques se guardan en memoria: al cerrar el programa se borran.
El cálculo de ventas todavía no guarda un historial ni descuenta combustible.
La pantalla de Reportes todavía muestra texto fijo.

Para probar rápido
- Guardar T1 con capacidad 100 y disponible 50.
- Regresar al menú y volver a Tanques: T1 debe seguir apareciendo.
- Probar otra vez con t1: debe avisar que el código ya existe.
- Probar capacidad 100 y disponible 150: debe rechazarlo.
- En Ventas, usar Superior, precio 100,25 y cantidad 2: debe dar L. 200.50.

Pendientes
- Relacionar los tanques con el combustible que contienen.
- Guardar las ventas y descontar lo vendido del tanque.
- Armar reportes con los datos registrados.
- Conservar los datos al cerrar y volver a abrir el programa.

En CAMBIOS.txt está el detalle del avance más reciente.
