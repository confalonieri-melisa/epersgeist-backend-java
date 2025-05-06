package ar.edu.unq.epersgeist.controller.dto;

import ar.edu.unq.epersgeist.modelo.ReporteSantuarioMasCorrupto;

public record ReporteDTO(String nombre, MediumResponseDTO medium, Long cantidadDemoniosTotal, Long cantidadDemoniosLibres) {

    public static ReporteDTO desdeModelo(ReporteSantuarioMasCorrupto reporte) {
        return new ReporteDTO(
                reporte.getNombre(),
                MediumResponseDTO.desdeModelo(reporte.getMedium()),
                reporte.getCantidadDemoniosTotal(),
                reporte.getCantidadDemoniosLibres());
    }
}