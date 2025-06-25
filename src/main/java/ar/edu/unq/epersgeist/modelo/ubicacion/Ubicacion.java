package ar.edu.unq.epersgeist.modelo.ubicacion;

import ar.edu.unq.epersgeist.modelo.estadistica.Auditoria;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.Where;

import java.util.List;

@Getter @Setter @NoArgsConstructor

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)
@Where(clause = "deleted = false")
public abstract class Ubicacion extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nombre;

    @Check(constraints = "flujo_de_energia >= 0 AND flujo_de_energia <= 100")
    private int flujoDeEnergia;

    @Transient
    private List<Coordenada> coordenadas;

    public Ubicacion(@NonNull String nombre, @NonNull Integer flujoDeEnergia, @NonNull List<Coordenada> coordenadas) {
        this.nombre = nombre;
        this.flujoDeEnergia = flujoDeEnergia;
        this.coordenadas = coordenadas;
    }

    public int energiaRecuperadaMedium() {
        return (int) (this.getFlujoDeEnergia() * this.porcentajeExtraEnergia());
    }

    public abstract double porcentajeExtraEnergia();

    public int energiaRecuperadaAngel() {
        return this.getFlujoDeEnergia();
    }

    public int energiaRecuperadaDemonio() {
        return this.getFlujoDeEnergia();
    }

    public boolean esCompatibleConAngelical(){
        return true;
    }

    public boolean esCompatibleConDemoniaco(){
        return true;
    }
}