package ar.edu.unq.epersgeist.modelo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

public class Comparacion {
    private RealidadParalela realidadA;
    private Corrupcion corrupcionA;
    private RealidadParalela realidadB;
    private Corrupcion corrupcionB;
    private String analisis;

    public Comparacion(RealidadParalela realidadA, Corrupcion corrupcionA,
                       RealidadParalela realidadB, Corrupcion corrupcionB) {
        this.realidadA = realidadA;
        this.corrupcionA = corrupcionA;
        this.realidadB = realidadB;
        this.corrupcionB = corrupcionB;
        this.analisis = this.generarAnalisis();
    }

    private String generarAnalisis() {
        StringBuilder analisis = new StringBuilder();

        analisis.append(this.compararCorrupcion() + "\n");

        analisis.append(this.compararDominantes(corrupcionA.getAngelesDominantes(), corrupcionB.getAngelesDominantes(),
                "ángeles") + "\n");
        analisis.append(this.compararDominantes(corrupcionA.getDemoniosDominantes(), corrupcionB.getDemoniosDominantes(),
                "demonios") + "\n");

        analisis.append(this.compararEventos() + "\n");

        return analisis.toString();
    }

    private String compararCorrupcion() {
        if (corrupcionA.getCorrupcionFinal() > corrupcionB.getCorrupcionFinal()) {
            return "La realidad A tiene mayor corrupción que la realidad B. ";
        } else if (corrupcionA.getCorrupcionFinal() < corrupcionB.getCorrupcionFinal()) {
            return "La realidad B tiene mayor corrupción que la realidad A. ";
        } else {
            return "Ambas realidades tienen el mismo nivel de corrupción. ";
        }
    }

    private String compararDominantes(int dominantesA, int dominantesB, String tipoDominante) {
        if (dominantesA > dominantesB) {
            return "La realidad A tiene más " + tipoDominante + " dominantes que la realidad B. ";
        } else if (dominantesA < dominantesB) {
            return "La realidad B tiene más " + tipoDominante + " dominantes que la realidad A. ";
        } else {
            return "Ambas realidades tienen el mismo número de " + tipoDominante + " dominantes. ";
        }
    }

    private String compararEventos() {
        int cantidadEventosA = realidadA.getEventos().size();
        int cantidadEventosB = realidadB.getEventos().size();

        int diferenciaEventos = Math.abs(cantidadEventosA - cantidadEventosB);

        if (cantidadEventosA > cantidadEventosB) {
            return "La realidad A tiene " + diferenciaEventos + " más eventos que la realidad B. ";
        } else if (cantidadEventosA < cantidadEventosB) {
            return "La realidad B tiene " + diferenciaEventos + " más eventos que la realidad A. ";
        } else {
            return "Ambas realidades tienen la misma cantidad de eventos. ";
        }
    }
}
