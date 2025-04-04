package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.ConexionInvalidaException;
import ar.edu.unq.epersgeist.modelo.exception.EspirituNoLibreException;
import ar.edu.unq.epersgeist.modelo.exception.EspirituYMediumEnDistintasUbicaiconesException;
import ar.edu.unq.epersgeist.modelo.exception.LimiteConexionException;
import lombok.*;

import jakarta.persistence.*;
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
    private Integer nivelDeConexion;

    @ManyToOne
    private Ubicacion ubicacion;
    private Boolean estaLibre;

    public Espiritu(@NonNull String nombre, Integer nivelDeConexion, @NonNull Ubicacion ubicacion) {
        this.nombre = nombre;
        this.nivelDeConexion = this.checkNivelConexion(nivelDeConexion);
        this.ubicacion = ubicacion;
        this.estaLibre = true;
    }

    public Espiritu(@NonNull String nombre, @NonNull Ubicacion ubicacion) {
        this.nombre = nombre;
        this.nivelDeConexion = 0;
        this.ubicacion = ubicacion;
        this.estaLibre = true;
    }

    private Integer checkNivelConexion(Integer nivelDeConexion) {
        if (nivelDeConexion > 100 || nivelDeConexion < 0) {
            throw new ConexionInvalidaException();
        }
        return nivelDeConexion;
    }

    public Espiritu aumentarConexion(Medium medium) {
            this.espirituEnLibertad();
            this.estanEnLaMismaUbicacion(medium.getUbicacion());

            this.nivelDeConexion += (int)(medium.getMana()*0.2);
            this.estaLibre = false;
            medium.conectarseAEspiritu(this);

            return this;
    }

    private void espirituEnLibertad () {
        if (!estaLibre) {
            throw new EspirituNoLibreException(this);
        }
    }

    private void estanEnLaMismaUbicacion (Ubicacion ubicacionMedium) {
        if (ubicacionMedium.getNombre() == this.ubicacion.getNombre()) {
            throw new EspirituYMediumEnDistintasUbicaiconesException(this, ubicacionMedium);
        }
    }

    /*public void aumentarConexion(Medium medium) {
        if (this.getNivelDeConexion() > 90) {
            throw new LimiteConexionException(this);
        }
        this.nivelDeConexion += 10;
        medium.conectarseAEspiritu(this);
    }*/

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Integer getNivelDeConexion() {
        return nivelDeConexion;
    }

    public String getNombre() {
        return nombre;
    }
}