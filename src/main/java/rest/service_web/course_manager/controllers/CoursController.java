package rest.service_web.course_manager.controllers;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import rest.service_web.course_manager.dtos.CoursRequestDTO;
import rest.service_web.course_manager.dtos.CoursResponseDTO;
import rest.service_web.course_manager.services.CoursService;

import java.util.List;

@RestController
@RequestMapping("/cours")
@RequiredArgsConstructor
public class CoursController {

        private final CoursService coursService;

        /**
         * ==================================================================================================
         * CREATE ONE : Création d'un cours
         * POST /cours
         */
        @PostMapping
        public ResponseEntity<CoursResponseDTO> createCours(
                        @Valid @RequestBody CoursRequestDTO request) {

                CoursResponseDTO response = coursService.createCours(request);

                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(response);
        }

        /**
         * ==================================================================================================
         * CREATE MANY : Création de plusieurs cours à la fois
         * POST /cours/batch
         */
        @PostMapping("/batch")
        public ResponseEntity<List<CoursResponseDTO>> createCours(
                        @Valid @RequestBody List<@Valid CoursRequestDTO> requests) {

                List<CoursResponseDTO> response = coursService.createCours(requests);

                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(response);
        }

        /**
         * ==================================================================================================
         * READ ALL : Récupération de tous les cours par tri
         * Le paramètre de tri par defaut est le "tirte"
         * GET /cours
         */
        @GetMapping
        public ResponseEntity<List<CoursResponseDTO>> getAllCours(
                        @RequestParam(defaultValue = "titre") String sortBy) {

                List<CoursResponseDTO> cours = coursService.getAllCours(sortBy);

                return ResponseEntity.ok(cours);
        }

        /**
         * ==================================================================================================
         * READ ONE : Recherche d'un cours par ID
         * GET /cours/{id}
         */
        @GetMapping("/{id}")
        public ResponseEntity<CoursResponseDTO> getCoursById(
                        @PathVariable Long id) {

                return ResponseEntity.ok(
                                coursService.getCoursById(id));
        }

        /**
         * ==================================================================================================
         * READ BY TITRE : Recherche d'un cours par titre
         * GET /cours/titre/{titre}
         */
        @GetMapping("/titre/{titre}")
        public ResponseEntity<CoursResponseDTO> getCoursByTitre(
                        @PathVariable String titre) {

                return ResponseEntity.ok(
                                coursService.getCoursByTitre(titre));
        }

        /**
         * ==================================================================================================
         * READ BY ENSEIGNANT : Récupération des cours par enseignant
         * GET /cours/enseignant/{enseignant}
         */
        @GetMapping("/enseignant/{nomEnseinant}")
        public ResponseEntity<List<CoursResponseDTO>> getCoursByEnseignant(
                        @PathVariable String nomEnseinant) {

                return ResponseEntity.ok(
                                coursService.getByEnseignant(nomEnseinant));
        }

        /**
         * ==================================================================================================
         * UPDATE : Modification d'un cours
         * PUT /cours/{id}
         */
        @PutMapping("/{id}")
        public ResponseEntity<CoursResponseDTO> updateCours(
                        @PathVariable Long id,
                        @Valid @RequestBody CoursRequestDTO request) {

                return ResponseEntity.ok(
                                coursService.updateCours(id, request));
        }


        /**
         * ==================================================================================================
         * PARIEL UPDATE : Modification d'un cours partielement
         * PATCH /cours/{id}
         */
        @PatchMapping("/{id}")
        public  ResponseEntity<CoursResponseDTO> patchCours(@PathVariable Long id, 
                        @Valid @RequestBody CoursRequestDTO request) {
                return ResponseEntity.ok(coursService.patchCours(id, request));
                                }
        /**
         * ==================================================================================================
         * DELETE : Suppression d'un cours
         * DELETE /cours/{id}
         */
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteCours(
                        @PathVariable Long id) {

                coursService.deleteCours(id);

                return ResponseEntity.noContent().build();
        }
}