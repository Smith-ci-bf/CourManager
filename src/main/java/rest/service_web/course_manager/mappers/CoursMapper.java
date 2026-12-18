package rest.service_web.course_manager.mappers;

import org.springframework.stereotype.Component;

import rest.service_web.course_manager.dtos.CoursRequestDTO;
import rest.service_web.course_manager.dtos.CoursResponseDTO;
import rest.service_web.course_manager.entities.Cours;

@Component
public class CoursMapper {

    // Pour évité l'intanciation d(un mapper)
    private CoursMapper() {
        throw new IllegalStateException("Utility class");
    }

    // Entity vers Response DTO
    public static CoursResponseDTO toResponse(Cours cours) {

        return new CoursResponseDTO(
                cours.getId(),
                cours.getTitre(),
                cours.getEnseignant(),
                cours.getVolumeHoraire(),
                cours.isActif());
    }

    // Request DTO vers Entity
    public static Cours toEntity(CoursRequestDTO request) {

        Cours cours = new Cours();

        cours.setTitre(request.titre());
        cours.setEnseignant(request.enseignant());
        cours.setVolumeHoraire(request.volumeHoraire());

        cours.setActif(
                request.actif() != null && request.actif());

        return cours;
    }

    // Mise à jour d'une Entity existante
    public static void updateEntity(
            CoursRequestDTO request,
            Cours cours) {

        cours.setTitre(request.titre());
        cours.setEnseignant(request.enseignant());
        cours.setVolumeHoraire(request.volumeHoraire());
        cours.setActif(request.actif());
    }

}