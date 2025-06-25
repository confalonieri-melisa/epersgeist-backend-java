package ar.edu.unq.epersgeist.modelo.estadistica;

import ar.edu.unq.epersgeist.modelo.medium.Medium;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

public class ReporteSantuarioMasCorrupto {
    private String nombre;
    private Medium medium;
    private Long cantidadDemoniosTotal;
    private Long cantidadDemoniosLibres;

    public ReporteSantuarioMasCorrupto(String nombre, Medium medium, Long cantDemoniosTotal, Long cantDemoniosLibres) {
        this.nombre = nombre;
        this.medium = medium;
        this.cantidadDemoniosTotal = cantDemoniosTotal;
        this.cantidadDemoniosLibres = cantDemoniosLibres;
    }
}