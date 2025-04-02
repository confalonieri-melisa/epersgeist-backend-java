package ar.edu.unq.epersgeist.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor

@Entity
@DiscriminatorValue("Demoniaco")
public class Demoniaco extends Espiritu{

    public Demoniaco(String nombre, Integer nivelDeConexion, Ubicacion ubicacion) {
        super(nombre, nivelDeConexion, ubicacion);
    }

    public Demoniaco(String nombre, Ubicacion ubicacion) {
        super(nombre, ubicacion);
    }
}
