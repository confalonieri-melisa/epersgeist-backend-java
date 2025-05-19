package ar.edu.unq.epersgeist.persistencia;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor
public class ClosenessDTO {
    private Long id;
    private Double closeness;

    public ClosenessDTO(Long id, Double closeness) {
        this.id = id;
        this.closeness = closeness;
    }
}