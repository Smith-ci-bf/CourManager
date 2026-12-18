package rest.service_web.course_manager.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "cours")
public class Cours {


    /**
     * ===========================================
     * Déclaration des attributs de la classe cours
    */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titre", nullable = false, unique = true)
    private String titre;

    @Column(name = "enseignant")
    private String enseignant;

    @Column(name = "volumeHoraire")
    private Integer volumeHoraire;

    @Column(name = "actif")
    private boolean actif;

    /**
     * ===========================================
     * Les relation avec les autres classes
     */


}
