package ar.edu.unq.epersgeist.modelo.espiritu;

import ar.edu.unq.epersgeist.exception.TipoEspirituInvalidoException;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;

public enum TipoEspiritu {
    ANGELICAL {
        @Override
        public Espiritu crear(String nombre, Ubicacion ubicacion, Coordenada coordenada) {
            return new Angelical(nombre, ubicacion, coordenada);
        }
    },

    DEMONIACO {
        @Override
        public Espiritu crear(String nombre, Ubicacion ubicacion, Coordenada coordenada) {
            return new Demoniaco(nombre, ubicacion, coordenada);
        }
    };

    public abstract Espiritu crear(String nombre, Ubicacion ubicacion, Coordenada coordenada);

    public static TipoEspiritu desdeString(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "angelical" -> ANGELICAL;
            case "demoniaco" -> DEMONIACO;
            default -> throw new TipoEspirituInvalidoException();
        };
    }
}