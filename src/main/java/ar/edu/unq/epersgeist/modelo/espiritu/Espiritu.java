package ar.edu.unq.epersgeist.modelo.espiritu;

import ar.edu.unq.epersgeist.exception.DominarRecursivoException;
import ar.edu.unq.epersgeist.exception.EspirituNoLibreException;
import ar.edu.unq.epersgeist.exception.EspirituYMediumEnDistintasUbicacionesException;
import ar.edu.unq.epersgeist.exception.MediumConMuchoFlowException;
import ar.edu.unq.epersgeist.modelo.medium.Medium;
import ar.edu.unq.epersgeist.modelo.estadistica.Auditoria;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import lombok.*;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Where;

@Getter @Setter @NoArgsConstructor

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)
@Where(clause = "deleted = false")

public abstract class Espiritu extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    @ColumnDefault("0")
    @Check(constraints = "nivel_de_conexion >= 0 AND nivel_de_conexion <= 100")
    private Integer nivelDeConexion;

    @ManyToOne
    private Ubicacion ubicacion;

    @Transient
    private Coordenada coordenada;

    @ManyToOne
    private Medium medium;

    @OneToOne
    private Espiritu dominante;

    public Espiritu(@NonNull String nombre, @NonNull Ubicacion ubicacion, @NonNull Coordenada coordenada) {
        this.nombre = nombre;
        this.nivelDeConexion = 0;
        this.ubicacion = ubicacion;
        this.coordenada = coordenada;
    }

    public Espiritu aumentarConexion(Medium medium) {
        this.checkEspirituEnLibertad();
        this.estanEnLaMismaUbicacion(medium.getUbicacion());
        var nivelTotal = this.nivelDeConexion + (int) (medium.getMana() * 0.2);

        if(nivelTotal > 100) {
            throw new MediumConMuchoFlowException();
        }

        this.setNivelDeConexion(nivelTotal);
        this.setMedium(medium);
        medium.conectarseAEspiritu(this);

        return this;
    }

    public void checkEspirituEnLibertad() {
        if (medium != null || dominante != null) {
            throw new EspirituNoLibreException(this);
        }
    }

    public abstract void checkPuedeSerInvocadoEn(Ubicacion ubicacion);

    private void estanEnLaMismaUbicacion(Ubicacion ubicacionMedium) {
        if (!ubicacionMedium.getId().equals(this.ubicacion.getId())) {
            throw new EspirituYMediumEnDistintasUbicacionesException(this, ubicacionMedium);
        }
    }

    public void descansar() {
        int conexionTotal = this.nivelDeConexion + this.energiaRecuperadaDesdeUbicacion();
        this.nivelDeConexion = Math.min(conexionTotal, 100);
    }

    public abstract int energiaRecuperadaDesdeUbicacion();

    public boolean estaDesvinculado() {
        return (this.medium == null);
    }

    public void aplicarPenalizacion(int penalizacion) {
        int nivelPerdido = this.getNivelDeConexion() - penalizacion;

        if (nivelPerdido <= 0) {
            this.setNivelDeConexion(0);
            this.desvincularDeMedium();
        } else {
            this.setNivelDeConexion(nivelPerdido);
        }
    }

    public void desvincularDeMedium() {
        this.medium = null;
    }

    public void mover(Ubicacion ubicacionNueva, Coordenada coordenadaNueva) {
        this.ubicacion = ubicacionNueva;
        this.coordenada = coordenadaNueva;
        int penalizacion = this.perdidaEnergiaPorUbicacion(ubicacionNueva);
        this.aplicarPenalizacion(penalizacion);
    }

    public abstract int perdidaEnergiaPorUbicacion(Ubicacion ubicacion);

    public void dominarEspiritu(Espiritu espirituADominar) {
        if (espirituADominar.getDominante() != null || espirituADominar.getMedium() != null) {
            throw new EspirituNoLibreException(espirituADominar);
        }
        if (this.dominante != null && espirituADominar.getId().equals(this.dominante.getId())) {
            throw new DominarRecursivoException();
        }
        espirituADominar.setDominante(this);
    }

    public abstract boolean esAngelical();
}