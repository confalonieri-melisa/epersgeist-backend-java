package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.TipoUbicacionInvalidaException;

public enum TipoUbicacion {
    CEMENTERIO {
        @Override
        public Ubicacion crear(String nombre, int flujoEnergia) {
            return new Cementerio(nombre, flujoEnergia);
        }
    },

    SANTUARIO {
        @Override
        public Ubicacion crear(String nombre, int flujoEnergia) {
            return new Santuario(nombre, flujoEnergia);
        }
    };

    public abstract Ubicacion crear(String nombre, int flujoEnergia);

    public static TipoUbicacion desdeString(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "cementerio" -> CEMENTERIO;
            case "santuario" -> SANTUARIO;
            default -> throw new TipoUbicacionInvalidaException();
        };
    }
}