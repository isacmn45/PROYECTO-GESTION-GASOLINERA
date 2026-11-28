package gasolinera;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Guardo los tanques mientras el programa está abierto. */
public class SistemaGasolinera {

    private final ArrayList<Tanque> tanques = new ArrayList<>();

    public void agregarTanque(Tanque tanque) {
        if (tanque == null) {
            throw new IllegalArgumentException("El tanque es obligatorio.");
        }
        for (Tanque registrado : tanques) {
            if (registrado.getCodigo().equalsIgnoreCase(tanque.getCodigo())) {
                throw new IllegalArgumentException("Ya existe un tanque con ese código.");
            }
        }
        tanques.add(tanque);
    }

    public List<Tanque> getTanques() {
        // Devuelvo una copia para que no me cambien la lista desde las ventanas.
        return Collections.unmodifiableList(new ArrayList<>(tanques));
    }
}
