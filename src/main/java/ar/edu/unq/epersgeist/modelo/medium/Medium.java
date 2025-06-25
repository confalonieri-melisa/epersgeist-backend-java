package ar.edu.unq.epersgeist.modelo.medium;

import ar.edu.unq.epersgeist.exception.ExorcistaSinAngelesException;
import ar.edu.unq.epersgeist.exception.MediumsEnDistintasUbicacionesException;
import ar.edu.unq.epersgeist.modelo.espiritu.Angelical;
import ar.edu.unq.epersgeist.modelo.espiritu.Demoniaco;
import ar.edu.unq.epersgeist.modelo.espiritu.Espiritu;
import ar.edu.unq.epersgeist.modelo.estadistica.Auditoria;
import ar.edu.unq.epersgeist.modelo.ubicacion.Coordenada;
import ar.edu.unq.epersgeist.modelo.ubicacion.Ubicacion;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.Where;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter @Setter @NoArgsConstructor

@Entity
@Where(clause = "deleted = false")
public class Medium extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Check(constraints = "mana_max >= 0")
    private Integer manaMax;

    @Check(constraints = "mana <= mana_max AND mana >= 0")
    private Integer mana;

    @ManyToOne
    private Ubicacion ubicacion;

    @Transient
    private Coordenada coordenada;

    @OneToMany (mappedBy = "medium", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    private Set<Espiritu> espiritus = new HashSet<>();

    public Medium(@NonNull String nombre, @NonNull Integer manaMax, @NonNull Integer mana, @NonNull Ubicacion ubicacion, @NonNull Coordenada coordenada) {
        this.nombre = nombre;
        this.manaMax = manaMax;
        this.mana = mana;
        this.ubicacion = ubicacion;
        this.coordenada = coordenada;
    }

    public void conectarseAEspiritu(Espiritu espiritu) {
        this.espiritus.add(espiritu);
    }

    public Espiritu invocar(Espiritu espiritu) {
        espiritu.checkEspirituEnLibertad();
        espiritu.checkPuedeSerInvocadoEn(this.ubicacion);

        if (this.mana >= 10) {
            this.mana -= 10;
            espiritu.setUbicacion(this.ubicacion);
            espiritu.setCoordenada(this.coordenada);
        }
        return espiritu;
    }
  
    public void descansar() {
        int manaTotal = this.mana + ubicacion.energiaRecuperadaMedium();
        this.mana = Math.min(manaTotal, this.manaMax);
        this.espiritus.forEach(Espiritu::descansar);
    }

    public void exorcizar(Medium mediumAExorcizar, List<Angelical> angeles, List<Demoniaco> demonios) {
        this.verificarMismaUbicacion(mediumAExorcizar);
        this.verificarEspiritusParaExorcismo(angeles);
        for (Angelical angel : angeles) {
            if (!demonios.isEmpty()) {
                Demoniaco demonio = demonios.getFirst();
                angel.atacarA(demonio);

                if (demonio.estaDesvinculado()) {
                    demonios.remove(demonio);
                }
            }
        }
    }

    public void verificarMismaUbicacion(Medium mediumAExorcizar) {
        if (!this.ubicacion.equals(mediumAExorcizar.getUbicacion())) {
            throw new MediumsEnDistintasUbicacionesException(this, mediumAExorcizar);
        }
    }

    public void verificarEspiritusParaExorcismo(List<Angelical> angeles) {
        if (angeles.isEmpty()) {
            throw new ExorcistaSinAngelesException();
        }
    }

    public void mover(Ubicacion ubicacionNueva, Coordenada coordenadaNueva) {
        this.ubicacion = ubicacionNueva;
        this.coordenada = coordenadaNueva;
        this.espiritus.forEach(espiritu -> espiritu.mover(ubicacionNueva, coordenadaNueva));
    }
}