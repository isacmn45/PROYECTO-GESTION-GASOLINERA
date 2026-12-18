package gasolinera;

/** El Diesel tiene precio de mayoreo: 2% menos desde 50 galones. */
public class Diesel extends Combustible {

    public static final double GALONES_MAYOREO = 50;
    public static final double DESCUENTO_MAYOREO = 0.02;

    private double galonesMayoreo = GALONES_MAYOREO; // Atributo propio

    public Diesel(String codigo, String nombre, double precio) {
        super(codigo, nombre, precio);
    }

    public double getGalonesMayoreo() {
        return galonesMayoreo;
    }

    @Override
    public String getTipo() {
        return "Diesel";
    }

    @Override
    public double calcularVenta(double galones) {
        Validaciones.positivo(galones, "La cantidad de galones");
        double subtotal = galones * precio;
        if (galones >= galonesMayoreo) {
            subtotal = subtotal * (1 - DESCUENTO_MAYOREO);
        }
        return subtotal;
    }

    @Override
    public String getDetalleRegla() {
        if (getGalonesVendidos() >= galonesMayoreo) {
            return "(incluye 2% menos por mayoreo)";
        }
        return "";
    }
}
