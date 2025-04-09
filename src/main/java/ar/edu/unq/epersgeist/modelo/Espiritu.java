package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.ConexionInvalidaException;
import ar.edu.unq.epersgeist.modelo.exception.EspirituNoLibreException;
import ar.edu.unq.epersgeist.modelo.exception.EspirituYMediumEnDistintasUbicacionesException;
import ar.edu.unq.epersgeist.modelo.randomizador.RandomGenerator;
import ar.edu.unq.epersgeist.modelo.randomizador.TrueRandom;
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

    @Transient
    private RandomGenerator generator;

    public Espiritu(@NonNull String nombre, @NonNull Ubicacion ubicacion) {
        this.nombre = nombre;
        this.nivelDeConexion = 0;
        this.ubicacion = ubicacion;
        this.generator = new TrueRandom();
    }

    public Espiritu(@NonNull String nombre, @NonNull Ubicacion ubicacion, RandomGenerator generator) {
        this.nombre = nombre;
        this.nivelDeConexion = 0;
        this.ubicacion = ubicacion;
        this.generator = generator;
    }

    public Espiritu aumentarConexion(Medium medium) {
        this.espirituEnLibertad();
        this.estanEnLaMismaUbicacion(medium.getUbicacion());

        this.nivelDeConexion += (int) (medium.getMana() * 0.2);
        this.medium = medium;

        medium.conectarseAEspiritu(this);

        return this;
    }

    public void espirituEnLibertad() {
        if (medium != null) {
            throw new EspirituNoLibreException(this);
        }
    }

    private void estanEnLaMismaUbicacion(Ubicacion ubicacionMedium) {
        if (ubicacionMedium.getId() != this.ubicacion.getId()) {
            throw new EspirituYMediumEnDistintasUbicacionesException(this, ubicacionMedium);
        }
    }

    public void descansar() {
        if (this.nivelDeConexion + 5 > 100) {
            this.nivelDeConexion = 100;
        } else {
            this.nivelDeConexion += 5;
        }
    }

    public boolean estaDesvinculado() {
        return (this.medium == null);
    }


    public void aplicarPenalizacion(int daño) {
        int nivelDañado = this.getNivelDeConexion() - daño;

        if (nivelDañado <= 0) {
            this.setNivelDeConexion(0);
            this.desvincularDeMedium();
        } else {
            this.setNivelDeConexion(nivelDañado);
        }
    }

    public void desvincularDeMedium() {
        this.medium = null;
    }
}