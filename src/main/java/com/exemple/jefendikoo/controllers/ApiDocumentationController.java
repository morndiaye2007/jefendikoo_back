package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api-doc")
@CrossOrigin("*")
public class ApiDocumentationController {

    @Operation(summary = "API Endpoints Overview", description = "Provides an overview of all available API endpoints and their purposes")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "API documentation retrieved successfully")
    })
    @GetMapping("/endpoints")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getApiEndpoints() {
        Map<String, Object> documentation = new HashMap<>();
        
        
        // Objets endpoints
        Map<String, String> objetsEndpoints = new HashMap<>();
        objetsEndpoints.put("GET /api-webService/objets/all", "Get all objects with filters");
        objetsEndpoints.put("GET /api-webService/objets/disponibles", "Get all available objects");
        objetsEndpoints.put("GET /api-webService/objets/{id}", "Get object by ID");
        objetsEndpoints.put("POST /api-webService/objets", "Create new object");
        objetsEndpoints.put("POST /api-webService/objets/with-image", "Create new object with image");
        objetsEndpoints.put("PUT /api-webService/objets/{id}", "Update object");
        objetsEndpoints.put("DELETE /api-webService/objets/{id}", "Delete object");
        objetsEndpoints.put("GET /api-webService/objets/proprietaire/{proprietaireId}", "Get objects by owner");
        objetsEndpoints.put("GET /api-webService/objets/loues-par-locataire/{locataireId}", "Get objects rented by tenant");
        objetsEndpoints.put("GET /api-webService/objets/visibles-par-preteur/{preteurId}", "Get objects visible to lender");
        
        // Utilisateurs endpoints
        Map<String, String> utilisateursEndpoints = new HashMap<>();
        utilisateursEndpoints.put("GET /api-webService/utilisateurs/all", "Get all users");
        utilisateursEndpoints.put("GET /api-webService/utilisateurs/{id}", "Get user by ID");
        utilisateursEndpoints.put("POST /api-webService/utilisateurs", "Create new user");
        utilisateursEndpoints.put("PUT /api-webService/utilisateurs/{id}", "Update user");
        utilisateursEndpoints.put("DELETE /api-webService/utilisateurs/{id}", "Delete user");
        utilisateursEndpoints.put("GET /api-webService/utilisateurs/role/{role}", "Get users by role");
        
        // Locations endpoints
        Map<String, String> locationsEndpoints = new HashMap<>();
        locationsEndpoints.put("GET /api-webService/locations/all", "Get all rentals");
        locationsEndpoints.put("GET /api-webService/locations/{id}", "Get rental by ID");
        locationsEndpoints.put("POST /api-webService/locations", "Create new rental");
        locationsEndpoints.put("PUT /api-webService/locations/{id}", "Update rental");
        locationsEndpoints.put("DELETE /api-webService/locations/{id}", "Delete rental");
        
        // Paiements endpoints
        Map<String, String> paiementsEndpoints = new HashMap<>();
        paiementsEndpoints.put("GET /api-webService/paiments/all", "Get all payments");
        paiementsEndpoints.put("GET /api-webService/paiments/{id}", "Get payment by ID");
        paiementsEndpoints.put("POST /api-webService/paiments", "Create new payment");
        paiementsEndpoints.put("PUT /api-webService/paiments/{id}", "Update payment");
        paiementsEndpoints.put("DELETE /api-webService/paiments/{id}", "Delete payment");
        
        // Avis endpoints
        Map<String, String> avisEndpoints = new HashMap<>();
        avisEndpoints.put("GET /api-webService/avis/all", "Get all reviews");
        avisEndpoints.put("GET /api-webService/avis/{id}", "Get review by ID");
        avisEndpoints.put("POST /api-webService/avis", "Create new review");
        avisEndpoints.put("PUT /api-webService/avis/{id}", "Update review");
        avisEndpoints.put("DELETE /api-webService/avis/{id}", "Delete review");
        
        // Images endpoints
        Map<String, String> imagesEndpoints = new HashMap<>();
        imagesEndpoints.put("POST /api-webService/images/upload", "Upload image");
        imagesEndpoints.put("GET /api-webService/images/{filename}", "Get image by filename");
        
        // Statistiques endpoints
        Map<String, String> statistiquesEndpoints = new HashMap<>();
        statistiquesEndpoints.put("GET /api-webService/statistiques/globales", "Get global statistics");
        statistiquesEndpoints.put("GET /api-webService/statistiques/utilisateur/{utilisateurId}", "Get user statistics");
        statistiquesEndpoints.put("GET /api-webService/statistiques/objet/{objetId}", "Get object statistics");
        statistiquesEndpoints.put("GET /api-webService/statistiques/role/{utilisateurId}", "Get role-based statistics");
        
        // Add all endpoint groups to documentation
        documentation.put("objets", objetsEndpoints);
        documentation.put("utilisateurs", utilisateursEndpoints);
        documentation.put("locations", locationsEndpoints);
        documentation.put("paiements", paiementsEndpoints);
        documentation.put("avis", avisEndpoints);
        documentation.put("images", imagesEndpoints);
        documentation.put("statistiques", statistiquesEndpoints);
        
        return Response.ok().setPayload(documentation).setMessage("API endpoints documentation");
    }
    
    @Operation(summary = "Frontend Integration Guide", description = "Provides guidance for frontend integration with the API")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Integration guide retrieved successfully")
    })
    @GetMapping("/integration-guide")
    @ResponseStatus(HttpStatus.OK)
    public Response<Object> getIntegrationGuide() {
        Map<String, Object> guide = new HashMap<>();
        
        // Base URL
        guide.put("baseUrl", "/api-webService");
        
        // Application flow
        Map<String, Object> appFlow = new HashMap<>();
        appFlow.put("description", "Application de location d'objets sans authentification");
        appFlow.put("access", "Accès libre à tous les endpoints");
        
        // Common request format
        Map<String, Object> requestFormat = new HashMap<>();
        requestFormat.put("content-type", "application/json");
        
        // Common response format
        Map<String, Object> responseFormat = new HashMap<>();
        responseFormat.put("status", "Response status (OK, BAD_REQUEST, etc.)");
        responseFormat.put("payload", "Actual data returned by the endpoint");
        responseFormat.put("metadata", "Pagination information if applicable");
        responseFormat.put("message", "Human-readable message");
        
        // Error handling
        Map<String, Object> errorHandling = new HashMap<>();
        errorHandling.put("400", "Bad Request - Check request format and validation");
        errorHandling.put("404", "Not Found - Check resource ID");
        errorHandling.put("500", "Internal Server Error - Contact backend team");
        
        guide.put("application", appFlow);
        guide.put("requestFormat", requestFormat);
        guide.put("responseFormat", responseFormat);
        guide.put("errorHandling", errorHandling);
        
        return Response.ok().setPayload(guide).setMessage("Frontend integration guide");
    }
}