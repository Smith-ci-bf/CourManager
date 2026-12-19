
package rest.service_web.course_manager.services;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import rest.service_web.course_manager.dtos.CoursRequestDTO;
import rest.service_web.course_manager.dtos.CoursResponseDTO;
import rest.service_web.course_manager.entities.Cours;
import rest.service_web.course_manager.mappers.CoursMapper;
import rest.service_web.course_manager.repositories.CoursRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class CoursService {

    private static final String COURS_NOT_FOUND_MESSAGE = "Cours introuvable avec l'identifiant : ";
    private static final String COURS_TITRE_NOT_FOUND_MESSAGE = "Cours introuvable avec le titre : ";

    private final CoursRepository coursRepository;

    /**
     * ==================================================================================================
     * CREATE ONE : Création d'un cours
     */
    public CoursResponseDTO createCours(CoursRequestDTO request) {

        // Vérifier si le titre existe déjà

        if (coursRepository.existsByTitreIgnoreCase(request.titre())) {
            throw new IllegalArgumentException(
                    "Un cours avec ce titre existe déjà : " + request.titre());
        }

        // Conversion DTO vers Entity
        Cours cours = CoursMapper.toEntity(request);

        // Enregistrement
        Cours savedCours = coursRepository.save(cours);

        // Conversion Entity vers DTO
        return CoursMapper.toResponse(savedCours);
    }

    /**
     * ==================================================================================================
     * CREATE MANY : Création plusieurs cours à la fois
     */
    public List<CoursResponseDTO> createCours(List<CoursRequestDTO> requests) {

        Set<String> titres = new HashSet<>();

        for (CoursRequestDTO request : requests) {

            // Vérifie les doublons dans la liste de cours à inserer dans la base de donnnée

            if (!titres.add(request.titre().toLowerCase().trim())) {
                throw new IllegalArgumentException(
                        "Le titre est présent plusieurs fois dans la liste : "
                                + request.titre());
            }

            // vérifier les doublons dans la base de donnée
            if (coursRepository.existsByTitreIgnoreCase(request.titre())) {
                throw new IllegalArgumentException(
                        "Un cours avec ce titre existe déjà : " + request.titre());
            }

        }

        // Conversion DTO vers Entity
        List<Cours> coursList = requests.stream()
                .map(CoursMapper::toEntity)
                .toList();

        // Conversion Entity vers DTO
        List<Cours> coursSave = coursRepository.saveAll(coursList);
        return coursSave.stream()
                .map(CoursMapper::toResponse)
                .toList();
    }

    /**
     * ==================================================================================================
     * READ ALL : Récupération de tous les cours simplement sans filtrage
     */
    @Transactional(readOnly = true)
    public List<CoursResponseDTO> getAllCours() {

        List<Cours> cours = coursRepository.findAll();

        if (cours.isEmpty()) {
            throw new EntityNotFoundException(
                    "Aucun cours n'est disponible pour le moment. SORY");
        }

        return cours.stream()
                .map(CoursMapper::toResponse)
                .toList();
    }

    /**
     * ==================================================================================================
     * READ ALL : Récupération de tous les cours avec filtrage
     */
    @Transactional(readOnly = true)
    public List<CoursResponseDTO> getAllCours(String sortBy) {

        Sort sort = Sort.by(sortBy).ascending();

        List<Cours> cours = coursRepository.findAll(sort);

        if (cours.isEmpty()) {
            throw new EntityNotFoundException(
                    "Aucun cours n'est disponible pour le moment. SORY");
        }

        return cours.stream()
                .map(CoursMapper::toResponse)
                .toList();
    }

    /**
     * ==================================================================================================
     * READ BY PAGE: Récupération par pargination
     */
    @Transactional(readOnly = true)
    public Page<CoursResponseDTO> getAllCoursByPage(Pageable pageable) {

        Page<Cours> cours = coursRepository.findAll(pageable);

        if (cours.isEmpty()) {
            throw new EntityNotFoundException(
                    "Aucun cours n'est disponible pour le moment.");
        }

        return cours.map(CoursMapper::toResponse);
    }

    /**
     * ==================================================================================================
     * READ ONE: Recherche d'un cours par ID
     */
    @Transactional(readOnly = true)
    public CoursResponseDTO getCoursById(Long id) {

        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        COURS_NOT_FOUND_MESSAGE + id));

        return CoursMapper.toResponse(cours);
    }

    /**
     * ==================================================================================================
     * READ BY ENSEIGNANT : Récupération de les cours par enseignant
     */
    public List<CoursResponseDTO> getByEnseignant(String enseignant) {

        List<Cours> cours = coursRepository.findByEnseignantContainingIgnoreCase(enseignant);

        if (cours.isEmpty()) {
            throw new EntityNotFoundException(
                    "Aucun cours n'est disponible pour cet enseignant " + enseignant + "pour le moment. PLEASE");
        }
        return cours.stream()
                .map(CoursMapper::toResponse)
                .toList();
    }

    /**
     * ==================================================================================================
     * READ ONE BY TITRE: Recherche d'un cours par TITRE
     */
    @Transactional(readOnly = true)
    public CoursResponseDTO getCoursByTitre(String titre) {

        // Vérifie si le cours avec ce titre existe déja en base
        Cours cours = coursRepository.findByTitreIgnoreCase(titre)
                .orElseThrow(() -> new EntityNotFoundException(
                        COURS_TITRE_NOT_FOUND_MESSAGE + titre));

        return CoursMapper.toResponse(cours);
    }

    /**
     * UPDATE : Modification d'un cours completement
     */
    public CoursResponseDTO updateCours(Long id, CoursRequestDTO request) {

        // Vérifier l'existence du cours
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        COURS_NOT_FOUND_MESSAGE + id));

        // Vérifier si le titre est déjà utilisé par un autre cours
        if (coursRepository.existsByTitreIgnoreCase(
                request.titre())) {

            throw new IllegalArgumentException(
                    "Un autre cours possède déjà ce titre : " + request.titre());
        }

        // Mise à jour de l'entité
        CoursMapper.updateEntity(request, cours);

        return CoursMapper.toResponse(cours);
    }

    /**
     * UPDATE : Modification d'un cours partielement
     */

   @Transactional
public CoursResponseDTO patchCours(Long id, CoursRequestDTO request) {

    Cours cours = coursRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(COURS_NOT_FOUND_MESSAGE + id));

    if (request.titre() != null && !request.titre().equalsIgnoreCase(cours.getTitre())) {
        if (coursRepository.existsByTitreIgnoreCase(request.titre())) {
            throw new IllegalArgumentException(request.titre() + " : Ce titre existe déjà");
        }
        cours.setTitre(request.titre());
    }

    if (request.enseignant() != null) {
        cours.setEnseignant(request.enseignant());
    }

    if (request.volumeHoraire() != null) {
        if (request.volumeHoraire() < 0) {
            throw new IllegalArgumentException("Le volume horaire doit être un entier positif");
        }
        cours.setVolumeHoraire(request.volumeHoraire());
    }

    if (request.actif() != null) {
        cours.setActif(request.actif());
    }

    return CoursMapper.toResponse(coursRepository.save(cours));
}

    /**
     * DELETE : Suppression d'un cours
     */
    public void deleteCours(Long id) {

        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        COURS_NOT_FOUND_MESSAGE + id));

        coursRepository.delete(cours);
    }
}