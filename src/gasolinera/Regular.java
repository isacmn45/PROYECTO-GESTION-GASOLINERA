package gasolinera;

public class Regular extends Combustible {

    public Regular(String codigo, String nombre, double precio) {
        super(codigo, nombre, precio);
    }

    @Override
    public double calcularVenta(double galones) {
        Validaciones.positivo(galones, "La cantidad de galones");
        return Validaciones.positivo(galones * precio, "El total de la venta");
    }
}
