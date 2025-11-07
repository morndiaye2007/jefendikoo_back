package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.services.StatistiqueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("statistiques")
@RequiredArgsConstructor
@CrossOrigin("*")
public class StatistiqueController {

    private final StatistiqueService statistiqueService;

    @Operation(summary = "Get statistiques globales", description = "Récupère les statistiques globales de la plateforme")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/globales")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getStatistiquesGlobales() {
        try {
            Map<String, Object> stats = statistiqueService.getStatistiquesGlobales();
            return Response.ok().setPayload(stats).setMessage("Statistiques globales récupérées");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }

    @Operation(summary = "Get statistiques par utilisateur", description = "Récupère les statistiques pour un utilisateur spécifique")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/utilisateur/{utilisateurId}")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getStatistiquesUtilisateur(@PathVariable Long utilisateurId) {
        try {
            Map<String, Object> stats = statistiqueService.getStatistiquesUtilisateur(utilisateurId);
            return Response.ok().setPayload(stats).setMessage("Statistiques utilisateur récupérées");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }

    @Operation(summary = "Get statistiques par objet", description = "Récupère les statistiques pour un objet spécifique")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/objet/{objetId}")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getStatistiquesObjet(@PathVariable Long objetId) {
        try {
            Map<String, Object> stats = statistiqueService.getStatistiquesObjet(objetId);
            return Response.ok().setPayload(stats).setMessage("Statistiques objet récupérées");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }
    
    @Operation(summary = "Get statistiques par rôle", description = "Récupère les statistiques spécifiques à un rôle utilisateur")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success"),
        @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"),
        @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
    })
    @GetMapping("/role/{utilisateurId}")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getStatistiquesParRole(@PathVariable Long utilisateurId) {
        try {
            Map<String, Object> stats = statistiqueService.getStatistiquesParRole(utilisateurId);
            return Response.ok().setPayload(stats).setMessage("Statistiques par rôle récupérées");
        } catch (Exception ex) {
            return Response.badRequest().setMessage(ex.getMessage());
        }
    }
}