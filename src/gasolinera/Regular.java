package gasolinera;

/** La Regular se cobra al precio normal, sin recargos ni descuentos. */
public class Regular extends Combustible {

    private int octanaje = 87; // Atributo propio

    public Regular(String codigo, String nombre, double precio) {
        super(codigo, nombre, precio);
    }

    public int getOctanaje() {
        return octanaje;
    }

    @Override
    public String getTipo() {
        return "Regular";
    }

    @Override
    public double calcularVenta(double galones) {
        Validaciones.positivo(galones, "La cantidad de galones");
        return galones * precio;
    }
}
