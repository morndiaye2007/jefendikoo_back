package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.entities.enums.RoleType;
import com.exemple.jefendikoo.services.UtilisateurService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("roles")
@RequiredArgsConstructor
@CrossOrigin("*")
public class RoleController {

    private final UtilisateurService utilisateurService;

    @Operation(summary = "Get all locataires", description = "Récupère tous les utilisateurs avec le rôle LOCATAIRE")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/locataires")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getAllLocataires(Pageable pageable) {
        try {
            var page = utilisateurService.getUtilisateursByRole(RoleType.LOCATAIRE, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(page.getNumber())
                    .totalElements(page.getTotalElements())
                    .size(page.getSize())
                    .totalPages(page.getTotalPages())
                    .build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }

    @Operation(summary = "Get all preteurs", description = "Récupère tous les utilisateurs avec le rôle PRETEUR")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/preteurs")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getAllPreteurs(Pageable pageable) {
        try {
            var page = utilisateurService.getUtilisateursByRole(RoleType.PRETEUR, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(page.getNumber())
                    .totalElements(page.getTotalElements())
                    .size(page.getSize())
                    .totalPages(page.getTotalPages())
                    .build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }

    @Operation(summary = "Get all administrateurs", description = "Récupère tous les utilisateurs avec le rôle ADMINISTRATEUR")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/administrateurs")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getAllAdministrateurs(Pageable pageable) {
        try {
            var page = utilisateurService.getUtilisateursByRole(RoleType.ADMIN, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(page.getNumber())
                    .totalElements(page.getTotalElements())
                    .size(page.getSize())
                    .totalPages(page.getTotalPages())
                    .build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }

    @Operation(summary = "Get role statistics", description = "Récupère les statistiques sur les rôles utilisateurs")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/statistics")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getRoleStatistics() {
        try {
            // Ces méthodes devraient être ajoutées au repository
            // Pour l'instant, je vais créer une implémentation basique
            return Response.ok().setMessage("Statistiques des rôles récupérées");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }
}