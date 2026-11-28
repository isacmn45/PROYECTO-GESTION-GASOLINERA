package gasolinera;

public class Superior extends Combustible {

    public Superior(String codigo, String nombre, double precio) {
        super(codigo, nombre, precio);
    }

    @Override
    public double calcularVenta(double galones) {
        Validaciones.positivo(galones, "La cantidad de galones");
        return Validaciones.positivo(galones * precio, "El total de la venta");
    }
}
