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
@RequestMapping("acces-utilisateur")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AccesUtilisateurController {

    private final ObjetService objetService;

    @Operation(summary = "Get objets loués par un locataire", description = "Get all objets rented by a specific locataire")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/objets-loues/locataire/{locataireId}")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getObjetsLouesParLocataire(
            @PathVariable Long locataireId,
            Pageable pageable) {
        try {
            var page = objetService.getObjetsLouesParLocataire(locataireId, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(page.getNumber())
                    .totalElements(page.getTotalElements())
                    .size(page.getSize())
                    .totalPages(page.getTotalPages())
                    .build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata)
                    .setMessage("Objets loués par le locataire récupérés avec succès");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }

    @Operation(summary = "Get objets visibles par un prêteur", description = "Get all objets visible to a specific prêteur (only his own objects)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/objets-visibles/preteur/{preteurId}")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getObjetsVisiblesParPreteur(
            @PathVariable Long preteurId,
            Pageable pageable) {
        try {
            var page = objetService.getObjetsVisiblesParPreteur(preteurId, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder()
                    .number(page.getNumber())
                    .totalElements(page.getTotalElements())
                    .size(page.getSize())
                    .totalPages(page.getTotalPages())
                    .build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata)
                    .setMessage("Objets visibles par le prêteur récupérés avec succès");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }
}