package rest.service_web.course_manager.repositories;

import rest.service_web.course_manager.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CoursRepository extends JpaRepository<Cours, Long> {

    // Rechercher un cours par son titre sans tenir compte des majuscules et minuscules
    Optional<Cours> findByTitreIgnoreCase(String titre);

    //Rechercher par enseignant sans tenir compte des majuscules et minuscules
    List<Cours> findByEnseignantContainingIgnoreCase(String enseignant);

    // Verifier l'existance d'un cours sans tenir compte des majuscules et minuscules
    boolean existsByTitreIgnoreCase(String titre);


}