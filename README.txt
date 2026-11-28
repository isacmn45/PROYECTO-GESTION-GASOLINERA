PROYECTO GESTION GASOLINERA

Este es nuestro proyecto de Programación 2, hecho en Java con Swing y NetBeans.
Lo vamos avanzando por partes.

Lo que corregimos
- Arreglamos el inicio: antes ejecutábamos el proyecto y no se abría el menú.
- Corregimos la opción Superior, que por un nombre distinto terminaba creando un Diesel.
- Dejamos todo en galones, porque había campos que decían litros y el cálculo usaba galones.
- Validamos los campos vacíos y los números para mostrar un mensaje cuando algo está mal.
- Evitamos precios y cantidades de venta de cero o negativos, además de NaN e infinito.
- Corregimos los tanques para que el disponible no sea negativo ni pase de la capacidad.
- Dejamos el total de la venta con dos decimales.
- Ajustamos los archivos .form junto con el código para seguir editando las ventanas en NetBeans.

Lo nuevo que agregamos
- Agregamos SistemaGasolinera para guardar una lista de tanques mientras el programa está abierto.
- Pasamos el mismo sistema entre las ventanas para que los tanques no se pierdan al volver al menú.
- Ahora podemos guardar varios tanques y verlos juntos en la pantalla.
- Evitamos repetir códigos de tanque, aunque los escribamos con otras mayúsculas o con espacios al inicio o al final.
- Hicimos que Limpiar borre los campos sin quitar los tanques que ya guardamos.
- Agregamos Validaciones para reunir las revisiones de datos en un solo lugar.
- Agregamos soporte para escribir decimales con punto o coma, sin separadores de miles.
- Dejamos los comentarios cortos y en primera persona.

Para probar rápido
- Guarda T1 con capacidad 100 y disponible 50.
- Regresa al menú y vuelve a Tanques: T1 debe seguir apareciendo.
- Prueba otra vez con t1: debe avisar que el código ya existe.
- Prueba capacidad 100 y disponible 150: debe rechazarlo.
- En Ventas, usa Superior, precio 100,25 y cantidad 2: debe dar L. 200.50.

Lo que nos falta
- Relacionar los tanques con el combustible que contienen.
- Guardar las ventas y descontar lo vendido del tanque.
- Armar reportes con los datos registrados; por ahora el reporte muestra texto fijo.
- Guardar los datos para que no se borren al cerrar el programa.

En CAMBIOS.txt está el detalle del avance más reciente.
