package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.ConexionInvalidaException;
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
    @Check(constraints = "nivelDeConexion >= 0 AND nivelDeConexion <= 100")
    private Integer nivelDeConexion;

    @ManyToOne
    private Ubicacion ubicacion;

    @ManyToOne
    private Medium medium;

    public Espiritu(@NonNull String nombre, Integer nivelDeConexion, @NonNull Ubicacion ubicacion) {
        this.nombre = nombre;
        this.nivelDeConexion = this.checkNivelConexion(nivelDeConexion);
        this.ubicacion = ubicacion;
    }

    public Espiritu(@NonNull String nombre, @NonNull Ubicacion ubicacion) {
        this.nombre = nombre;
        this.nivelDeConexion = 0;
        this.ubicacion = ubicacion;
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
            this.medium = medium;

            medium.conectarseAEspiritu(this);

            return this;
    }

    private void espirituEnLibertad () {
        if (medium != null) {
            throw new EspirituNoLibreException(this);
        }
    }

    private void estanEnLaMismaUbicacion (Ubicacion ubicacionMedium) {
        if (ubicacionMedium.getId() != this.ubicacion.getId()) {
            throw new EspirituYMediumEnDistintasUbicacionesException(this, ubicacionMedium);
        }
    }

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

    public void descansar() {
        if (this.nivelDeConexion + 5 > 100) {
            this.nivelDeConexion = 100;
        } else {
            this.nivelDeConexion += 5;
        }
    }
}