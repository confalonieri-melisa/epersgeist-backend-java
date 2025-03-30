package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.ConexionInvalidaException;
import ar.edu.unq.epersgeist.modelo.exception.LimiteConexionException;
import lombok.*;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)

public abstract class Espiritu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer nivelDeConexion; // agregar default 0 (y check ?)
    private String nombre;
    private Ubicacion ubicacion;

    public Espiritu(Integer nivelDeConexion, @NonNull String nombre, @NonNull Ubicacion ubicacion) {
        this.nivelDeConexion = this.checkNivelConexion(nivelDeConexion);
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public Espiritu(@NonNull String nombre, @NonNull Ubicacion ubicacion) {
        this.nivelDeConexion = 0;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    private Integer checkNivelConexion(Integer nivelDeConexion) {
        if (nivelDeConexion > 100 || nivelDeConexion < 0) {
            throw new ConexionInvalidaException();
        }
        return nivelDeConexion;
    }

    public void aumentarConexion(Medium medium) {
        if (this.getNivelDeConexion() > 90) {
            throw new LimiteConexionException(this);
        }
        this.nivelDeConexion += 10;
        medium.conectarseAEspiritu(this);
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
}