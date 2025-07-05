package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;

public enum TipoEvento {
    TRIGGER,
    WHAT_IF;

    public static String quienSoyTrigger(Espiritu dominante) {
        return TRIGGER.conEtiqueta(dominante);
    }

    private String conEtiqueta(Espiritu dominante) {
        var sufijo = dominante.esAngelical() ? "_ANG" : "_DEM";
        return this.name() + sufijo;
    }
}
