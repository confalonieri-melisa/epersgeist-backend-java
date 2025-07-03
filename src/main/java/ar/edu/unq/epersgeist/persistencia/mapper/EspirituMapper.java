package ar.edu.unq.epersgeist.persistencia.mapper;

import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.persistencia.dto.EspirituRavenDTO;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Getter @Setter @NoArgsConstructor

@Component
public class EspirituMapper {

    public EspirituRavenDTO toRaven(Espiritu espiritu) {
        return EspirituRavenDTO.builder()
                .idSQL(espiritu.getId())
                .tipo(espiritu.getClass().getSimpleName())
                .nombre(espiritu.getNombre())
                .ubicacionId(espiritu.getUbicacion().getId())
                .dominanteId(espiritu.getDominante() != null ? espiritu.getDominante().getId() : null)
                .tipoDominante(espiritu.getDominante() != null ? espiritu.getDominante().getClass().getSimpleName(): null)
                .build();
    }

    public List<EspirituRavenDTO> toRavenList(List<Espiritu> espiritus) {
        var espiritusRaven = new ArrayList<EspirituRavenDTO>();
        for (Espiritu espiritu : espiritus) {
            espiritusRaven.add(this.toRaven(espiritu));
        }
        return espiritusRaven;
    }
}
