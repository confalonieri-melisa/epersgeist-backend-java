package ar.edu.unq.epersgeist.modelo.ubicacion;

import ar.edu.unq.epersgeist.exception.TipoUbicacionInvalidaException;

import java.util.List;

public enum TipoUbicacion {
    CEMENTERIO {
        @Override
        public Ubicacion crear(String nombre, int flujoEnergia, List<Coordenada> coordenadas) {
            return new Cementerio(nombre, flujoEnergia, coordenadas);
        }
    },

    SANTUARIO {
        @Override
        public Ubicacion crear(String nombre, int flujoEnergia, List<Coordenada> coordenadas) {
            return new Santuario(nombre, flujoEnergia, coordenadas);
        }
    };

    public abstract Ubicacion crear(String nombre, int flujoEnergia, List<Coordenada> coordenadas);

    public static TipoUbicacion desdeString(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "cementerio" -> CEMENTERIO;
            case "santuario" -> SANTUARIO;
            default -> throw new TipoUbicacionInvalidaException();
        };
    }
}