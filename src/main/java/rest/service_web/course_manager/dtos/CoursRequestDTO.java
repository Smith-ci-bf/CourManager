package rest.service_web.course_manager.dtos;

import jakarta.validation.constraints.*;

public record CoursRequestDTO(

                @NotBlank(message = "Le titre est obligatoire") 
                @Size(max = 255, message = "Le titre ne doit pas dépasser 255 caractères")
                String titre,

                @NotBlank(message = "Le nom de l'enseignant est obligatoire") String enseignant,

                @NotNull(message = "Le volume horaire est obligatoire") @Min(value = 1, message = "La quantité doit être un entier  supérieur à zéro (0)") Integer volumeHoraire,

                Boolean actif

) {
}