package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.controller.dto.medium.MediumResponseDTO;
import ar.edu.unq.epersgeist.modelo.estadistica.ReporteSantuarioMasCorrupto;

public record ReporteDTO(String nombre, MediumResponseDTO medium, Long cantidadDemoniosTotal, Long cantidadDemoniosLibres) {

    public static ReporteDTO desdeModelo(ReporteSantuarioMasCorrupto reporte) {
        return new ReporteDTO(
                reporte.getNombre(),
                reporte.getMedium() != null ? MediumResponseDTO.desdeModelo(reporte.getMedium()) : null,
                reporte.getCantidadDemoniosTotal(),
                reporte.getCantidadDemoniosLibres());
    }
}