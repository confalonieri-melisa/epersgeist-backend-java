package ar.edu.unq.epersgeist.modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

public class EventoExorcizar extends Evento {
    private Long mediumExorcistaId;
    private Long mediumExorcizadoId;

    public EventoExorcizar(TipoEvento tipo, Long mediumExorcistaId, Long mediumExorcizadoId) {
        super(tipo);
        this.mediumExorcistaId = mediumExorcistaId;
        this.mediumExorcizadoId = mediumExorcizadoId;
    }
}
