package ar.edu.unq.epersgeist.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Getter @Setter @NoArgsConstructor

@Entity
public class Medium implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Integer manaMax;
    private Integer mana;
    @ManyToOne
    private Ubicacion ubicacion;

    @OneToMany
    private Set<Angelical> espiritusAngelicales = new HashSet<>();
    @OneToMany
    private Set<Demoniaco> espiritusDemoniacos = new HashSet<>();

    public Medium(@NonNull String nombre, @NonNull Integer manaMax, @NonNull Integer mana, @NonNull Ubicacion ubicacion) {
        this.nombre = nombre;
        this.manaMax = manaMax;
        this.mana = mana;
        this.ubicacion = ubicacion;
    }

    public void conectarseAEspiritu(Espiritu espiritu) {

        //no mg preguntarle la clase, no mg ponerle un flag ninguno de los dos es escalable
        //ademas tengo que castearlo igual culpa de java

        //solucion temporal?
        if (espiritu instanceof Angelical) {
            this.espiritusAngelicales.add((Angelical) espiritu);
        } else {
            this.espiritusDemoniacos.add((Demoniaco) espiritu);
        }
    }



//    public void conectarseAEspiritu(Espiritu espiritu) {
//        this.espiritus.add(espiritu);
//    }

    public String getNombre() {
        return nombre;
    }

    public Integer getManaMax() {
        return manaMax;
    }

    public Integer getMana() {
        return mana;
    }

}