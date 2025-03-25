package ar.edu.unq.epersgeist.modelo;

import ar.edu.unq.epersgeist.modelo.exception.ConexionInvalidaException;
import ar.edu.unq.epersgeist.modelo.exception.LimiteConexionException;
import java.io.Serializable;


public class Espiritu implements Serializable {

    private Long id;
    private String tipo;
    private Integer nivelDeConexion;
    private String nombre;

    public Espiritu(String tipo, Integer nivelDeConexion , String nombre) {
        this.tipo = tipo;
        this.nivelDeConexion = this.checkNivelConexion(nivelDeConexion);
        this.nombre = nombre;
    }

    public Espiritu(String tipo, String nombre) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.nivelDeConexion = 0;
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

    public String getTipo() {
        return tipo;
    }

    public Integer getNivelDeConexion() {
        return nivelDeConexion;
    }

    public String getNombre() {
        return nombre;
    }
}