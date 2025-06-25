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
@DiscriminatorValue("Santuario")
public class Santuario extends Ubicacion {
    public Santuario(String nombre, Integer flujoDeEnergia, List<Coordenada> coordenadas) {
        super(nombre, flujoDeEnergia, coordenadas);
    }

    @Override
    public double porcentajeExtraEnergia() {
        return 1.5;
    }

    public int energiaRecuperadaDemonio() {
        return 0;
    }
    
    public boolean esCompatibleConDemoniaco() {
        return false;
    }
}