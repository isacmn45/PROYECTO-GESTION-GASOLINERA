package gasolinera;

/** Aquí reviso los datos antes de usarlos. */
final class Validaciones {

    private Validaciones() {
    }

    static String textoObligatorio(String texto, String campo) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " es obligatorio.");
        }
        // El punto y coma separa los datos en los archivos, por eso no lo permito.
        if (texto.contains(";")) {
            throw new IllegalArgumentException(campo + " no puede contener punto y coma (;).");
        }
        return texto.trim();
    }

    static double decimal(String texto, String campo) {
        String entrada = textoObligatorio(texto, campo).replace(',', '.');
        double valor;
        try {
            valor = Double.parseDouble(entrada);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    campo + " debe ser un número válido (ejemplo: 12.5 o 12,5).");
        }
        return finito(valor, campo);
    }

    static double finito(double valor, String campo) {
        if (!Double.isFinite(valor)) {
            throw new IllegalArgumentException(campo + " debe ser un número finito.");
        }
        return valor;
    }

    static double positivo(double valor, String campo) {
        finito(valor, campo);
        if (valor <= 0) {
            throw new IllegalArgumentException(campo + " debe ser mayor que cero.");
        }
        return valor;
    }

    static double noNegativo(double valor, String campo) {
        finito(valor, campo);
        if (valor < 0) {
            throw new IllegalArgumentException(campo + " no puede ser negativo.");
        }
        return valor;
    }
}
