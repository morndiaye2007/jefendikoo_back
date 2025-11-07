package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.services.ObjetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("objets-disponibles")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ObjetsDisponiblesController {

    private final ObjetService objetService;

    @Operation(summary = "Get all objets disponibles", description = "Get all objets with statut LIBRE available for rent")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getAllObjetsDisponibles(
            @RequestParam(required = false) String categorie,
            @RequestParam(required = false) Double prixMin,
            @RequestParam(required = false) Double prixMax,
            Pageable pageable) {
        try {
            // Créer une map de paramètres de recherche
            java.util.Map<String, String> searchParams = new java.util.HashMap<>();
            
            if (categorie != null && !categorie.isEmpty()) {
                searchParams.put("categorie", categorie);
            }
            
            if (prixMin != null) {
                searchParams.put("prixMin", prixMin.toString());
            }
            
            if (prixMax != null) {
                searchParams.put("prixMax", prixMax.toString());
            }
            
            // Ajouter le filtre pour les objets disponibles
            searchParams.put("statut", "LIBRE");
            
            var page = objetService.getAllObjets(searchParams, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(page.getNumber())
                    .totalElements(page.getTotalElements())
                    .size(page.getSize())
                    .totalPages(page.getTotalPages())
                    .build();
                    
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata)
                    .setMessage("Objets disponibles récupérés avec succès");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }
    
    @Operation(summary = "Get objets disponibles by categorie", description = "Get objets disponibles filtered by categorie")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/categorie/{categorie}")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getObjetsDisponiblesByCategorie(
            @PathVariable String categorie,
            Pageable pageable) {
        try {
            java.util.Map<String, String> searchParams = new java.util.HashMap<>();
            searchParams.put("categorie", categorie);
            searchParams.put("statut", "LIBRE");
            
            var page = objetService.getAllObjets(searchParams, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(page.getNumber())
                    .totalElements(page.getTotalElements())
                    .size(page.getSize())
                    .totalPages(page.getTotalPages())
                    .build();
                    
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata)
                    .setMessage("Objets disponibles par catégorie récupérés avec succès");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }
    
    @Operation(summary = "Get objets disponibles by price range", description = "Get objets disponibles filtered by price range")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/prix")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getObjetsDisponiblesByPrix(
            @RequestParam Double prixMin,
            @RequestParam Double prixMax,
            Pageable pageable) {
        try {
            java.util.Map<String, String> searchParams = new java.util.HashMap<>();
            searchParams.put("prixMin", prixMin.toString());
            searchParams.put("prixMax", prixMax.toString());
            searchParams.put("statut", "LIBRE");
            
            var page = objetService.getAllObjets(searchParams, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(page.getNumber())
                    .totalElements(page.getTotalElements())
                    .size(page.getSize())
                    .totalPages(page.getTotalPages())
                    .build();
                    
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata)
                    .setMessage("Objets disponibles par plage de prix récupérés avec succès");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }
}