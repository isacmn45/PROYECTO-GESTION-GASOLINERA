package gasolinera;

public class Tanque {

    private String codigo;
    private String tipo;
    private double capacidad;
    private double disponible;

    public Tanque(String codigo, String tipo, double capacidad, double disponible) {
        this.codigo = Validaciones.textoObligatorio(codigo, "El código");
        this.tipo = Validaciones.textoObligatorio(tipo, "El tipo");
        this.capacidad = Validaciones.positivo(capacidad, "La capacidad");
        this.disponible = Validaciones.noNegativo(disponible, "El disponible");
        if (disponible > capacidad) {
            throw new IllegalArgumentException("El disponible no puede superar la capacidad.");
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public double getDisponible() {
        return disponible;
    }

    /** Reviso si el tanque es del tipo pedido. Acepto "Super" y "Superior" como lo mismo. */
    public boolean esDeTipo(String otroTipo) {
        if (tipo.equalsIgnoreCase(otroTipo)) {
            return true;
        }
        boolean esteEsSuper = tipo.equalsIgnoreCase("Super") || tipo.equalsIgnoreCase("Superior");
        boolean otroEsSuper = otroTipo.equalsIgnoreCase("Super") || otroTipo.equalsIgnoreCase("Superior");
        return esteEsSuper && otroEsSuper;
    }

    public void descontarCombustible(double galones) {
        Validaciones.positivo(galones, "Los galones");
        if (galones > disponible) {
            throw new IllegalArgumentException(
                    "No hay suficiente combustible en el tanque " + codigo + ".");
        }
        disponible = disponible - galones;
    }

    /** Sumo galones al tanque: sirve para rellenarlo o para devolver una venta. */
    public void agregarCombustible(double galones) {
        Validaciones.positivo(galones, "Los galones");
        if (disponible + galones > capacidad) {
            throw new IllegalArgumentException(
                    "La cantidad supera la capacidad del tanque " + codigo + ".");
        }
        disponible = disponible + galones;
    }
}
