package gasolinera;

public class Tanque {

    private String codigo;
    private double capacidad;
    private double disponible;

    public Tanque(String codigo, double capacidad, double disponible) {
        this.codigo = Validaciones.textoObligatorio(codigo, "El código");
        this.capacidad = Validaciones.positivo(capacidad, "La capacidad");
        this.disponible = Validaciones.noNegativo(disponible, "El disponible");
        if (disponible > capacidad) {
            throw new IllegalArgumentException("El disponible no puede superar la capacidad.");
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public double getDisponible() {
        return disponible;
    }
}
