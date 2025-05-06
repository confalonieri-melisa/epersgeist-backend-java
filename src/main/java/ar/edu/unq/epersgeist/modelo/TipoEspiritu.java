package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.TipoEspirituInvalidoException;

public enum TipoEspiritu {
    ANGELICAL {
        @Override
        public Espiritu crear(String nombre, Ubicacion ubicacion) {
            return new Angelical(nombre, ubicacion);
        }
    },

    DEMONIACO {
        @Override
        public Espiritu crear(String nombre, Ubicacion ubicacion) {
            return new Demoniaco(nombre, ubicacion);
        }
    };

    public abstract Espiritu crear(String nombre, Ubicacion ubicacion);

    public static TipoEspiritu desdeString(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "angelical" -> ANGELICAL;
            case "demoniaco" -> DEMONIACO;
            default -> throw new TipoEspirituInvalidoException();
        };
    }
}