PROYECTO PROGRAMACION 2 GESTION GASOLINERA

Qué hace el programa
- Al abrir, el menú principal da la bienvenida y muestra un resumen: tanques,
  ventas y total vendido.
- Registrar tanques (Regular, Super, Diesel) con su capacidad y disponible en galones.
- Registrar, modificar y eliminar ventas. Cada venta descuenta del tanque y anota de cuál salió.
- El código de cada venta se genera solo: V001, V002, V003...
- El precio por galón se pone solo según el tipo. Los precios se cambian en el
  menú Precios (Ctrl+P), que muestra los tres tipos juntos. Al empezar son: Regular L. 95.00, Super L. 105.00,
  Diesel L. 90.00. Cada venta guarda el precio que tenía cuando se hizo.
- Guardar el método de pago (efectivo o tarjeta) y el descuento del 5%.
- Avisar cuando un tanque queda en 20% o menos.
- No dejar entrar a Ventas si no hay tanques o si todos están vacíos; el aviso
  "TANQUES VACÍOS - RELLENAR" ofrece ir directo a Tanques.
- Rellenar un tanque: en Tanques se elige en la lista "Rellenar tanque" (abajo de la
  lista de tanques) y se presiona Rellenar. Propone llenarlo completo, pero se puede
  escribir otra cantidad.
- Generar un reporte con todas las facturas, el total vendido y el estado de los tanques.
- Guardar y cargar los datos en archivos de texto (menú Archivo).

Clases
- Combustible (abstracta): datos de la venta, total, descuento y factura.
- Regular, Superior y Diesel: heredan de Combustible y cada una calcula distinto.
- Facturable (interfaz): generarDetalleFactura(), que se usa en Ventas y en Reportes.
- Tanque: capacidad y disponible; descuenta y devuelve combustible.
- SistemaGasolinera: listas de tanques y ventas, y lectura/escritura de archivos.
- Validaciones: revisa los datos que se escriben en las ventanas.
- MenuPrincipal, FrmTanques, FrmGasolinera y FrmReportes: las ventanas.

Reglas de precio (polimorfismo)
- Regular: galones x precio.
- Super: galones x precio + 3% por ser premium (95 octanos).
- Diesel: galones x precio, con 2% menos si se venden 50 galones o más.
- Además, si se marca "Aplicar descuento 5%", se resta 5% al subtotal.

Archivos
- Archivo > Guardar datos (Ctrl+G): guarda los tanques en el archivo que elijamos
  (por ejemplo tanques.txt); las ventas en ventas.txt y los precios en precios.txt,
  en la misma carpeta.
- Archivo > Cargar datos (Ctrl+O): se elige el archivo de tanques; las ventas se
  leen de ventas.txt en la misma carpeta. Si un archivo tiene un error, avisa
  en qué línea está y no cambia los datos que ya teníamos.
- Archivo > Exportar reporte (Ctrl+E): guarda el mismo reporte de la ventana Reportes.

Para probar rápido
1. En Tanques, guarda R1 (Regular) con capacidad 100 y disponible 10,
   y R2 (Regular) con capacidad 100 y disponible 100.
2. En Ventas, vende 30 galones de Regular: como R1 no alcanza, sale de R2.
3. Vende 5 galones de Regular: sale de R1 y avisa que R1 tiene nivel bajo.
4. Selecciona la primera venta en la tabla, escribe 40 galones y presiona Modificar:
   R2 debe quedar con 60.
5. Elimina una venta: los galones regresan a su tanque.
6. Con los precios iniciales, Super 2 galones: total L. 216.30 (105 x 2 + 3% premium).
7. Diesel 50 galones: total L. 4410.00 (90 x 50 con 2% menos por mayoreo).
   (Para estas pruebas necesitan un tanque Super y uno Diesel registrados.)
8. En Precios, cambien el de Regular a 100: al elegir Regular en Ventas debe salir 100.00.
9. Guarda con Archivo > Guardar datos, cierra el programa, ábrelo y usa Cargar datos.

En CAMBIOS.txt está el detalle de lo que cambiamos en esta versión.
