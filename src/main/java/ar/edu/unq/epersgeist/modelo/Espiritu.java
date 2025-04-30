package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.EspirituNoLibreException;
import ar.edu.unq.epersgeist.modelo.exception.EspirituYMediumEnDistintasUbicacionesException;
import lombok.*;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.ColumnDefault;

@Getter @Setter @NoArgsConstructor

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)

public abstract class Espiritu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    @ColumnDefault("0")
    @Check(constraints = "nivel_de_conexion >= 0 AND nivel_de_conexion <= 100")
    private Integer nivelDeConexion;

    @ManyToOne
    private Ubicacion ubicacion;

    @ManyToOne
    private Medium medium;

    public Espiritu(@NonNull String nombre, @NonNull Ubicacion ubicacion) {
        this.nombre = nombre;
        this.nivelDeConexion = 0;
        this.ubicacion = ubicacion;
    }

    public Espiritu aumentarConexion(Medium medium) {
        this.checkEspirituEnLibertad();
        this.estanEnLaMismaUbicacion(medium.getUbicacion());

        this.nivelDeConexion += (int) (medium.getMana() * 0.2);
        this.medium = medium;

        medium.conectarseAEspiritu(this);

        return this;
    }

    public void checkEspirituEnLibertad() {
        if (medium != null) {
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

    public abstract void mover(Ubicacion ubicacion);

    public abstract void aplicarPerdidaPorUbicacion();

    public void actualizarNivelDeConexionYDesvincularSiCorresponde(int nivelDeConexion){
        if (nivelDeConexion <= 0) {
            this.setNivelDeConexion(0);
            this.desvincularDeMedium();
        } else {
            this.setNivelDeConexion(nivelDeConexion);
        }
    }
}