package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.controller.dto.espiritu.EspirituResponseDTO;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.stream.Collectors;

public record PageDTO(List<EspirituResponseDTO> espiritus, Integer currentPage, Integer amountOfPages,
                      Integer amountOfElements, Sort.Direction orden) {

    public static PageDTO desdeModelo(Page<Espiritu> page) {

        return new PageDTO(
                page.getContent().stream().map(EspirituResponseDTO::desdeModelo).collect(Collectors.toList()),
                page.getNumber()+1,
                page.getTotalPages(),
                page.getNumberOfElements(),
                page.getSort().iterator().next().getDirection()
        );
    }

}