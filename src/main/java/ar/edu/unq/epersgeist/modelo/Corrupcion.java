package ar.edu.unq.epersgeist.modelo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor
public class Corrupcion {
    private int corrupcionFinal;
    private int demoniosDominantes;
    private int angelesDominantes;

    public Corrupcion(int corrupcionFinal, int demoniosDominantes, int angelesDominantes) {
        this.corrupcionFinal = corrupcionFinal;
        this.demoniosDominantes = demoniosDominantes;
        this.angelesDominantes = angelesDominantes;
    }
}
