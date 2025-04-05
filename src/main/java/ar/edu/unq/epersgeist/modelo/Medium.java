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


//    @OneToMany (mappedBy = "medium", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
//    private Set<Espiritu> espiritus = new HashSet<>();

    @OneToMany (mappedBy = "medium", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Set<Angelical> espiritusAngelicales = new HashSet<>();
    @OneToMany (mappedBy = "medium", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Set<Demoniaco> espiritusDemoniacos = new HashSet<>();

    public Medium(@NonNull String nombre, @NonNull Integer manaMax, @NonNull Integer mana, @NonNull Ubicacion ubicacion) {
        this.nombre = nombre;
        this.manaMax = manaMax;
        this.mana = mana;
        this.ubicacion = ubicacion;
    }

    public void conectarseAEspiritu(Espiritu espiritu) {


        //this.espiritus.add(espiritu);

        //esto doble dispatch vv
        if (espiritu instanceof Angelical) {
            this.espiritusAngelicales.add((Angelical) espiritu);
        } else {
            this.espiritusDemoniacos.add((Demoniaco) espiritu);
        }

        //que tan eficiente es 3 listas? para la bbdd el separar angelicales y demoniacos es facil, pero
        //para el modelo no esta bueno filtrar los angelicales y demoniacos cuando necesito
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