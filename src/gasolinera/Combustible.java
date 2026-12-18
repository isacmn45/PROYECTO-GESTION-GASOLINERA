package gasolinera;

/** Cada objeto Combustible representa una venta de un tipo de combustible. */
public abstract class Combustible implements Facturable {

    public static final String EFECTIVO = "Efectivo";
    public static final String TARJETA = "Tarjeta";

    protected String codigo;
    protected String nombre; // Aquí guardo el número de bomba.
    protected double precio;
    private double galonesVendidos;
    private String metodoPago = EFECTIVO;
    private boolean descuento;     // true si se aplicó el 5% de descuento
    private String codigoTanque;   // tanque del que salió el combustible

    public Combustible(String codigo, String nombre, double precio) {
        this.codigo = Validaciones.textoObligatorio(codigo, "El código");
        this.nombre = Validaciones.textoObligatorio(nombre, "El número de bomba");
        this.precio = Validaciones.positivo(precio, "El precio por galón");
    }

    /** Creo el objeto correcto según el tipo que viene del combo o del archivo. */
    public static Combustible crear(String tipo, String codigo, String nombre, double precio) {
        if (tipo.equalsIgnoreCase("Regular")) {
            return new Regular(codigo, nombre, precio);
        } else if (tipo.equalsIgnoreCase("Super") || tipo.equalsIgnoreCase("Superior")) {
            return new Superior(codigo, nombre, precio);
        } else if (tipo.equalsIgnoreCase("Diesel")) {
            return new Diesel(codigo, nombre, precio);
        } else {
            throw new IllegalArgumentException("Tipo de combustible desconocido: " + tipo);
        }
    }

    /** Tipo con el que se registran los tanques: Regular, Super o Diesel. */
    public abstract String getTipo();

    /** Cada tipo calcula el subtotal con su propia regla (polimorfismo). */
    public abstract double calcularVenta(double galones);

    public double getSubtotal() {
        return calcularVenta(galonesVendidos);
    }

    public double getDescuento() {
        if (descuento) {
            return getSubtotal() * 0.05;
        }
        return 0;
    }

    /** Total final que paga el cliente. */
    public double getTotal() {
        return getSubtotal() - getDescuento();
    }

    @Override
    public String generarDetalleFactura() {
        String factura = "Código: " + codigo
                + "\nNúmero de bomba: " + nombre
                + "\nCombustible: " + getTipo()
                + "\nTanque: " + codigoTanque
                + "\nGalones: " + formato(galonesVendidos)
                + "\nPrecio por galón: L. " + formato(precio)
                + "\nSubtotal: L. " + formato(getSubtotal()) + " " + getDetalleRegla();
        if (descuento) {
            factura = factura + "\nDescuento 5%: -L. " + formato(getDescuento());
        }
        factura = factura + "\nPago: " + metodoPago
                + "\nTotal: L. " + formato(getTotal());
        return factura;
    }

    /** Explicación corta de la regla del tipo. Las subclases la cambian si tienen una. */
    public String getDetalleRegla() {
        return "";
    }

    /** Muestro los números con dos decimales y punto, por ejemplo 200.50 */
    public static String formato(double valor) {
        return String.format(java.util.Locale.US, "%.2f", valor);
    }

    public void setGalonesVendidos(double galones) {
        this.galonesVendidos = Validaciones.positivo(galones, "Los galones vendidos");
    }

    public double getGalonesVendidos() {
        return galonesVendidos;
    }

    public void setMetodoPago(String metodoPago) {
        if (metodoPago.equalsIgnoreCase(EFECTIVO)) {
            this.metodoPago = EFECTIVO;
        } else if (metodoPago.equalsIgnoreCase(TARJETA)) {
            this.metodoPago = TARJETA;
        } else {
            throw new IllegalArgumentException("Método de pago desconocido: " + metodoPago);
        }
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setDescuento(boolean descuento) {
        this.descuento = descuento;
    }

    public boolean tieneDescuento() {
        return descuento;
    }

    public String getCodigoTanque() {
        return codigoTanque;
    }

    public void setCodigoTanque(String codigoTanque) {
        this.codigoTanque = codigoTanque;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }
}
