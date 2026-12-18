package gasolinera;

/** La Superior es premium: lleva un recargo del 3% sobre el precio. */
public class Superior extends Combustible {

    public static final double RECARGO_PREMIUM = 0.03;

    private int octanaje = 95; // Atributo propio

    public Superior(String codigo, String nombre, double precio) {
        super(codigo, nombre, precio);
    }

    public int getOctanaje() {
        return octanaje;
    }

    @Override
    public String getTipo() {
        return "Super";
    }

    @Override
    public double calcularVenta(double galones) {
        Validaciones.positivo(galones, "La cantidad de galones");
        return galones * precio * (1 + RECARGO_PREMIUM);
    }

    @Override
    public String getDetalleRegla() {
        return "(incluye 3% premium, " + octanaje + " octanos)";
    }
}
