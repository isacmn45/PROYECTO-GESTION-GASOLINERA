package gasolinera;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/** Guardo los tanques y ventas, y los paso a archivos de texto. */
public class SistemaGasolinera {

    private ArrayList<Tanque> tanques = new ArrayList<>();
    private ArrayList<Combustible> ventas = new ArrayList<>();
    // Número de la última venta. Solo sube, así un código nunca se repite
    // aunque se eliminen ventas.
    private int ultimoNumeroVenta = 0;

    // Precio por galón de cada tipo. Se cambian en el menú Precios.
    private double precioRegular = 95.00;
    private double precioSuper = 105.00;
    private double precioDiesel = 90.00;

    // ================= PRECIOS =================

    public double getPrecio(String tipo) {
        if (tipo.equalsIgnoreCase("Regular")) {
            return precioRegular;
        } else if (tipo.equalsIgnoreCase("Super") || tipo.equalsIgnoreCase("Superior")) {
            return precioSuper;
        } else if (tipo.equalsIgnoreCase("Diesel")) {
            return precioDiesel;
        } else {
            throw new IllegalArgumentException("Tipo de combustible desconocido: " + tipo);
        }
    }

    public void setPrecio(String tipo, double precio) {
        Validaciones.positivo(precio, "El precio de " + tipo);
        if (tipo.equalsIgnoreCase("Regular")) {
            precioRegular = precio;
        } else if (tipo.equalsIgnoreCase("Super") || tipo.equalsIgnoreCase("Superior")) {
            precioSuper = precio;
        } else if (tipo.equalsIgnoreCase("Diesel")) {
            precioDiesel = precio;
        } else {
            throw new IllegalArgumentException("Tipo de combustible desconocido: " + tipo);
        }
    }

    // ================= TANQUES =================

    public void agregarTanque(Tanque tanque) {
        if (buscarTanque(tanque.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un tanque con el código " + tanque.getCodigo() + ".");
        }
        tanques.add(tanque);
    }

    public ArrayList<Tanque> getTanques() {
        // Devuelvo una copia para que no me cambien la lista desde las ventanas.
        return new ArrayList<>(tanques);
    }

    /** Reviso si hay al menos un tanque con combustible para poder vender. */
    public boolean hayCombustible() {
        for (Tanque tanque : tanques) {
            if (tanque.getDisponible() > 0) {
                return true;
            }
        }
        return false;
    }

    /** Relleno un tanque que ya existe con los galones indicados. */
    public void rellenarTanque(String codigo, double galones) {
        Tanque tanque = buscarTanque(codigo);
        if (tanque == null) {
            throw new IllegalArgumentException("No existe un tanque con el código " + codigo + ".");
        }
        tanque.agregarCombustible(galones);
    }

    /** Busco un tanque por su código; si no existe devuelvo null. */
    public Tanque buscarTanque(String codigo) {
        for (Tanque tanque : tanques) {
            if (tanque.getCodigo().equalsIgnoreCase(codigo)) {
                return tanque;
            }
        }
        return null;
    }

    /** Busco el primer tanque del tipo pedido que tenga los galones suficientes. */
    private Tanque buscarTanqueConCombustible(String tipo, double galones) {
        boolean hayDelTipo = false;
        for (Tanque tanque : tanques) {
            if (tanque.esDeTipo(tipo)) {
                hayDelTipo = true;
                if (tanque.getDisponible() >= galones) {
                    return tanque;
                }
            }
        }
        if (!hayDelTipo) {
            throw new IllegalArgumentException("No hay un tanque registrado para " + tipo + ".");
        }
        throw new IllegalArgumentException("Ningún tanque de " + tipo + " tiene "
                + Combustible.formato(galones) + " galones disponibles.");
    }

    /** Tanque del que salió una venta. Si no lo encuentro, uso el primero de ese tipo. */
    private Tanque tanqueDeVenta(Combustible venta) {
        Tanque tanque = buscarTanque(venta.getCodigoTanque());
        if (tanque != null) {
            return tanque;
        }
        for (Tanque t : tanques) {
            if (t.esDeTipo(venta.getTipo())) {
                return t;
            }
        }
        throw new IllegalArgumentException("No se encontró el tanque de la venta.");
    }

    // ================= VENTAS =================

    /** Descuento el combustible de un tanque, anoto de qué tanque salió y guardo la venta. */
    public Tanque registrarVenta(Combustible venta) {
        double galones = venta.getGalonesVendidos();
        Tanque tanque = buscarTanqueConCombustible(venta.getTipo(), galones);
        tanque.descontarCombustible(galones);
        venta.setCodigoTanque(tanque.getCodigo());
        ventas.add(venta);
        int numero = numeroDeCodigo(venta.getCodigo());
        if (numero > ultimoNumeroVenta) {
            ultimoNumeroVenta = numero;
        }
        return tanque;
    }

    /** Código de la próxima venta: V001, V002, V003... */
    public String siguienteCodigoVenta() {
        return String.format("V%03d", ultimoNumeroVenta + 1);
    }

    /** Saco el número de un código como "V007". Si no tiene ese formato devuelvo 0. */
    private int numeroDeCodigo(String codigo) {
        if (codigo.startsWith("V")) {
            try {
                return Integer.parseInt(codigo.substring(1));
            } catch (NumberFormatException ex) {
                return 0; // Por ejemplo un código viejo escrito a mano.
            }
        }
        return 0;
    }

    public ArrayList<Combustible> getVentas() {
        return new ArrayList<>(ventas);
    }

    public double getTotalVendido() {
        double total = 0;
        for (Combustible venta : ventas) {
            total = total + venta.getTotal();
        }
        return total;
    }

    public Tanque modificarVenta(int indice, Combustible nuevaVenta) {
        validarIndice(indice);
        Combustible ventaAnterior = ventas.get(indice);
        Tanque tanqueAnterior = tanqueDeVenta(ventaAnterior);
        double galonesAnteriores = ventaAnterior.getGalonesVendidos();
        double galonesNuevos = nuevaVenta.getGalonesVendidos();

        // 1. Devuelvo al tanque lo que se había vendido antes.
        tanqueAnterior.agregarCombustible(galonesAnteriores);

        // 2. Busco de dónde sacar lo nuevo: primero intento con el mismo tanque.
        Tanque tanqueNuevo;
        if (tanqueAnterior.esDeTipo(nuevaVenta.getTipo())
                && tanqueAnterior.getDisponible() >= galonesNuevos) {
            tanqueNuevo = tanqueAnterior;
        } else {
            try {
                tanqueNuevo = buscarTanqueConCombustible(nuevaVenta.getTipo(), galonesNuevos);
            } catch (IllegalArgumentException ex) {
                // Si no alcanza, dejo el tanque como estaba y aviso el error.
                tanqueAnterior.descontarCombustible(galonesAnteriores);
                throw ex;
            }
        }

        // 3. Descuento lo nuevo y reemplazo la venta.
        tanqueNuevo.descontarCombustible(galonesNuevos);
        nuevaVenta.setCodigoTanque(tanqueNuevo.getCodigo());
        ventas.set(indice, nuevaVenta);
        return tanqueNuevo;
    }

    public void eliminarVenta(int indice) {
        validarIndice(indice);
        Combustible venta = ventas.get(indice);
        Tanque tanque = tanqueDeVenta(venta);
        tanque.agregarCombustible(venta.getGalonesVendidos());
        ventas.remove(indice);
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= ventas.size()) {
            throw new IllegalArgumentException("Seleccione una venta válida.");
        }
    }

    // ================= ARCHIVOS =================

    /** Las ventas se guardan en ventas.txt, en la misma carpeta que el archivo de tanques. */
    private File archivoDeVentas(File archivoTanques) {
        return new File(archivoTanques.getAbsoluteFile().getParent(), "ventas.txt");
    }

    /** Los precios se guardan en precios.txt, también en la misma carpeta. */
    private File archivoDePrecios(File archivoTanques) {
        return new File(archivoTanques.getAbsoluteFile().getParent(), "precios.txt");
    }

    public void guardarArchivo(File archivoTanques) throws IOException {
        PrintWriter archivo = new PrintWriter(archivoTanques);
        for (Tanque tanque : tanques) {
            archivo.println(tanque.getCodigo() + ";" + tanque.getTipo() + ";"
                    + tanque.getCapacidad() + ";" + tanque.getDisponible());
        }
        archivo.close();

        PrintWriter archivoVentas = new PrintWriter(archivoDeVentas(archivoTanques));
        for (Combustible venta : ventas) {
            archivoVentas.println(venta.getTipo() + ";" + venta.getCodigo() + ";"
                    + venta.getNombre() + ";" + venta.getPrecio() + ";"
                    + venta.getGalonesVendidos() + ";" + venta.getMetodoPago() + ";"
                    + venta.tieneDescuento() + ";" + venta.getCodigoTanque());
        }
        archivoVentas.close();

        PrintWriter archivoPrecios = new PrintWriter(archivoDePrecios(archivoTanques));
        archivoPrecios.println("Regular;" + precioRegular);
        archivoPrecios.println("Super;" + precioSuper);
        archivoPrecios.println("Diesel;" + precioDiesel);
        archivoPrecios.close();
    }

    /**
     * Primero leo todo en listas nuevas. Solo si los dos archivos están bien
     * reemplazo los datos; si hay un error, los datos actuales no cambian.
     */
    public void cargarArchivo(File archivoTanques) throws IOException {
        if (!archivoTanques.exists()) {
            throw new IOException("No existe el archivo " + archivoTanques.getName() + ".");
        }
        ArrayList<Tanque> tanquesLeidos = leerTanques(archivoTanques);

        ArrayList<Combustible> ventasLeidas = new ArrayList<>();
        File archivoVentas = archivoDeVentas(archivoTanques);
        if (archivoVentas.exists()) {
            ventasLeidas = leerVentas(archivoVentas);
        }

        // Si no hay precios.txt (archivos viejos), dejo los precios que ya tenía.
        double[] precios = {precioRegular, precioSuper, precioDiesel};
        File archivoPrecios = archivoDePrecios(archivoTanques);
        if (archivoPrecios.exists()) {
            precios = leerPrecios(archivoPrecios);
        }

        // Todo se leyó bien: ahora sí reemplazo los datos.
        tanques = tanquesLeidos;
        ventas = ventasLeidas;
        precioRegular = precios[0];
        precioSuper = precios[1];
        precioDiesel = precios[2];

        // Sigo la numeración desde el código más alto que venía en el archivo.
        ultimoNumeroVenta = 0;
        for (Combustible venta : ventas) {
            int numero = numeroDeCodigo(venta.getCodigo());
            if (numero > ultimoNumeroVenta) {
                ultimoNumeroVenta = numero;
            }
        }
    }

    private ArrayList<Tanque> leerTanques(File archivo) throws IOException {
        ArrayList<Tanque> lista = new ArrayList<>();
        Scanner lector = new Scanner(archivo);
        int numeroLinea = 0;
        try {
            while (lector.hasNextLine()) {
                numeroLinea++;
                String linea = lector.nextLine();
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] datos = linea.split(";");
                if (datos.length != 4) {
                    throw new IllegalArgumentException("se esperaban 4 datos (código;tipo;capacidad;disponible).");
                }
                Tanque tanque = new Tanque(datos[0], datos[1],
                        Double.parseDouble(datos[2]), Double.parseDouble(datos[3]));
                for (Tanque t : lista) {
                    if (t.getCodigo().equalsIgnoreCase(tanque.getCodigo())) {
                        throw new IllegalArgumentException("el código " + tanque.getCodigo() + " está repetido.");
                    }
                }
                lista.add(tanque);
            }
        } catch (NumberFormatException ex) {
            throw new IOException(archivo.getName() + ", línea " + numeroLinea + ": hay un número inválido.");
        } catch (IllegalArgumentException ex) {
            throw new IOException(archivo.getName() + ", línea " + numeroLinea + ": " + ex.getMessage());
        } finally {
            lector.close();
        }
        return lista;
    }

    private ArrayList<Combustible> leerVentas(File archivo) throws IOException {
        ArrayList<Combustible> lista = new ArrayList<>();
        Scanner lector = new Scanner(archivo);
        int numeroLinea = 0;
        try {
            while (lector.hasNextLine()) {
                numeroLinea++;
                String linea = lector.nextLine();
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] datos = linea.split(";");
                // Acepto el formato anterior (5 datos) y el nuevo (8 datos).
                if (datos.length != 5 && datos.length != 8) {
                    throw new IllegalArgumentException(
                            "se esperaban 8 datos (tipo;código;bomba;precio;galones;pago;descuento;tanque).");
                }
                Combustible venta = Combustible.crear(datos[0], datos[1], datos[2], Double.parseDouble(datos[3]));
                venta.setGalonesVendidos(Double.parseDouble(datos[4]));
                if (datos.length == 8) {
                    venta.setMetodoPago(datos[5]);
                    venta.setDescuento(datos[6].equals("true"));
                    venta.setCodigoTanque(datos[7]);
                }
                lista.add(venta);
            }
        } catch (NumberFormatException ex) {
            throw new IOException(archivo.getName() + ", línea " + numeroLinea + ": hay un número inválido.");
        } catch (IllegalArgumentException ex) {
            throw new IOException(archivo.getName() + ", línea " + numeroLinea + ": " + ex.getMessage());
        } finally {
            lector.close();
        }
        return lista;
    }

    /** Devuelvo los precios en un arreglo: [0] Regular, [1] Super, [2] Diesel. */
    private double[] leerPrecios(File archivo) throws IOException {
        double[] precios = {precioRegular, precioSuper, precioDiesel};
        Scanner lector = new Scanner(archivo);
        int numeroLinea = 0;
        try {
            while (lector.hasNextLine()) {
                numeroLinea++;
                String linea = lector.nextLine();
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] datos = linea.split(";");
                if (datos.length != 2) {
                    throw new IllegalArgumentException("se esperaban 2 datos (tipo;precio).");
                }
                double precio = Validaciones.positivo(Double.parseDouble(datos[1]), "El precio");
                if (datos[0].equalsIgnoreCase("Regular")) {
                    precios[0] = precio;
                } else if (datos[0].equalsIgnoreCase("Super")) {
                    precios[1] = precio;
                } else if (datos[0].equalsIgnoreCase("Diesel")) {
                    precios[2] = precio;
                } else {
                    throw new IllegalArgumentException("tipo desconocido: " + datos[0]);
                }
            }
        } catch (NumberFormatException ex) {
            throw new IOException(archivo.getName() + ", línea " + numeroLinea + ": hay un número inválido.");
        } catch (IllegalArgumentException ex) {
            throw new IOException(archivo.getName() + ", línea " + numeroLinea + ": " + ex.getMessage());
        } finally {
            lector.close();
        }
        return precios;
    }
}
