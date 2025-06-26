package ar.edu.unq.epersgeist.modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor

public class EventoExorcizar extends Evento {
    private Long mediumExorcistaId;
    private Long mediumExorcizadoId;
    private int demoniosExorcizados;

    public EventoExorcizar(TipoEvento tipo, Long mediumExorcistaId, Long mediumExorcizadoId, int demoniosExorcizados) {
        super(tipo);
        this.mediumExorcistaId = mediumExorcistaId;
        this.mediumExorcizadoId = mediumExorcizadoId;
        this.demoniosExorcizados = demoniosExorcizados;
    }
}
