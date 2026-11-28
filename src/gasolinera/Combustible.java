package gasolinera;

public abstract class Combustible {

    protected String codigo;
    protected String nombre;
    protected double precio;

    public Combustible(String codigo, String nombre, double precio) {
        this.codigo = Validaciones.textoObligatorio(codigo, "El código");
        this.nombre = Validaciones.textoObligatorio(nombre, "El nombre");
        this.precio = Validaciones.positivo(precio, "El precio por galón");
    }

    public abstract double calcularVenta(double galones);

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }
}
