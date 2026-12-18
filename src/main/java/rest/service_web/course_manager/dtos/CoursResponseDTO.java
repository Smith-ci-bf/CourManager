package rest.service_web.course_manager.dtos;


public record CoursResponseDTO(

        Long id,
        String titre,
        String enseignant,
        Integer volumeHoraire,
        boolean actif

) {
}