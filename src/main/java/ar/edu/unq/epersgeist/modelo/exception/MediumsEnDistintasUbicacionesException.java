package ar.edu.unq.epersgeist.modelo.exception;

import ar.edu.unq.epersgeist.modelo.Medium;

public class MediumsEnDistintasUbicacionesException extends RuntimeException {
    public MediumsEnDistintasUbicacionesException(Medium mediumExorcista, Medium mediumAExorcizar) {
        super("El medium [" + mediumExorcista.getNombre() + "] se encuentra en [" + mediumExorcista.getUbicacion().getNombre()
                + "] y el medium [" + mediumAExorcizar.getNombre() + "] se encuentra en [" + mediumAExorcizar.getUbicacion().getNombre() + "]");
    }
}
