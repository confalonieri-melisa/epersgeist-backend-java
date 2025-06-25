package ar.edu.unq.epersgeist.modelo.ubicacion;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor

@Entity
@DiscriminatorValue("Cementerio")
public class Cementerio extends Ubicacion {
    public Cementerio(String nombre, Integer flujoDeEnergia, List<Coordenada> coordenadas) {
        super(nombre, flujoDeEnergia, coordenadas);
    }

    @Override
    public double porcentajeExtraEnergia() {
        return 0.5;
    }

    public int energiaRecuperadaAngel() {
        return 0;
    }
    
    public boolean esCompatibleConAngelical() {
        return false;
    }
}