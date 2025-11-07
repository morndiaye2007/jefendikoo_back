package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.models.ObjetDTO;
import com.exemple.jefendikoo.models.UtilisateurDTO;
import com.exemple.jefendikoo.services.RechercheService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("recherche")
@RequiredArgsConstructor
@CrossOrigin("*")
public class RechercheController {

    private final RechercheService rechercheService;

    @Operation(summary = "Recherche globale", description = "Recherche dans tous les objets et utilisateurs")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/globale")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> rechercheGlobale(@RequestParam String terme, Pageable pageable) {
        try {
            Map<String, Object> resultats = rechercheService.rechercherGlobalement(terme, pageable);
            return Response.ok().setPayload(resultats).setMessage("Résultats de la recherche");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }

    @Operation(summary = "Recherche d'objets", description = "Recherche avancée d'objets avec filtres")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/objets")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> rechercheObjets(
            @RequestParam(required = false) String terme,
            @RequestParam(required = false) String categorie,
            @RequestParam(required = false) Double prixMin,
            @RequestParam(required = false) Double prixMax,
            @RequestParam(required = false) String statut,
            Pageable pageable) {
        try {
            Map<String, String> criteres = Map.of(
                "terme", terme != null ? terme : "",
                "categorie", categorie != null ? categorie : "",
                "prixMin", prixMin != null ? prixMin.toString() : "",
                "prixMax", prixMax != null ? prixMax.toString() : "",
                "statut", statut != null ? statut : ""
            );
            
            Page<ObjetDTO> resultats = rechercheService.rechercherObjets(criteres, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(resultats.getNumber())
                    .totalElements(resultats.getTotalElements())
                    .size(resultats.getSize())
                    .totalPages(resultats.getTotalPages())
                    .build();
            
            return Response.ok().setPayload(resultats.getContent()).setMetadata(metadata)
                    .setMessage("Résultats de la recherche d'objets");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }

    @Operation(summary = "Recherche d'utilisateurs", description = "Recherche d'utilisateurs par nom ou email")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/utilisateurs")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> rechercheUtilisateurs(
            @RequestParam String terme,
            Pageable pageable) {
        try {
            Page<UtilisateurDTO> resultats = rechercheService.rechercherUtilisateurs(terme, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(resultats.getNumber())
                    .totalElements(resultats.getTotalElements())
                    .size(resultats.getSize())
                    .totalPages(resultats.getTotalPages())
                    .build();
            
            return Response.ok().setPayload(resultats.getContent()).setMetadata(metadata)
                    .setMessage("Résultats de la recherche d'utilisateurs");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }
}