package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;

public enum TipoEvento {
    TRIGGER_ANG,
    TRIGGER_DEM,
    WHATIF_ANG,
    WHATIF_DEM;

    public static TipoEvento quienSoyTrigger(Espiritu dominante) {
        return dominante.esAngelical() ? TRIGGER_ANG : TRIGGER_DEM;
    }
}
