package ar.edu.unq.epersgeist.modelo;

public enum TipoUbicacion {
    CEMENTERIO {
        @Override
        public Ubicacion crear(String nombre, int flujoEnergia) {
            return new Cementerio(nombre, flujoEnergia);
        }
    },

    SANTURARIO {
        @Override
        public Ubicacion crear(String nombre, int flujoEnergia) {
            return new Santuario(nombre, flujoEnergia);
        }
    };

    public abstract Ubicacion crear(String nombre, int flujoEnergia);

    public static TipoUbicacion desdeString(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "cementerio" -> CEMENTERIO;
            case "santuario" -> SANTURARIO;
            default -> throw new IllegalArgumentException("Tipo de ubicacion no valido");
        };
    }
}