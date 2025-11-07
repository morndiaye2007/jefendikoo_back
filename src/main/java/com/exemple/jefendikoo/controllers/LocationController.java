package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.models.LocationDTO;
import com.exemple.jefendikoo.services.LocationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("locations")
@RequiredArgsConstructor
@CrossOrigin("*")

public class LocationController {
    
        private final LocationService locationService;

        @Operation(summary = "Create location", description = "this endpoint takes input location and saves it")
        @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @PostMapping()
        @ResponseStatus(HttpStatus.CREATED)
        public Response<Object> createLocation(@Valid @RequestBody LocationDTO locationDTO) {
            try {
                var dto = locationService.createLocation(locationDTO);
                return Response.ok().setPayload(dto).setMessage("location créé");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }

        @PutMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> updateLocation(@Parameter(name = "id", description = "the location id to updated") @PathVariable("id") Long id, @Valid @RequestBody LocationDTO locationDTO) {
            locationDTO.setId(id);
            try {
                var dto = locationService.updateLocation(locationDTO);
                return Response.ok().setPayload(dto).setMessage("location modifié");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }

        }

        @Operation(summary = "Read the location", description = "This endpoint is used to read location, it takes input id location")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "404", description = "Resource access does not exist"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getLocation(@Parameter(name = "id", description = "the type location id to valid") @PathVariable Long id) {
            try {
                var dto = locationService.getLocation(id);
                return Response.ok().setPayload(dto).setMessage("location trouvé");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }

        @Operation(summary = "Read all Budget", description = "It takes input param of the page and returns this list related")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/all")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getAllLocations(@RequestParam Map<String, String> searchParams, Pageable pageable) {
            var page = locationService.getAllLocations(searchParams, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
        }

        @Operation(summary = "Read all Budget", description = "It takes input param of the page and returns this list related")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/all-location-agent")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getAllPostesAgent(@RequestParam Map<String, String> searchParams, Pageable pageable, @RequestParam("idAgent") Long idAgent) {
            var page = locationService.getAllLocationsAgent(searchParams, pageable, idAgent);
            Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
        }
        
        @Operation(summary = "Get locations by statut", description = "Get all locations with a specific statut")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/statut/{statut}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getLocationsByStatut(@PathVariable String statut, Pageable pageable) {
            try {
                var page = locationService.getLocationsByStatut(statut, pageable);
                Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
                return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }
        
        @Operation(summary = "Get locations by utilisateur", description = "Get all locations for a specific utilisateur")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/utilisateur/{utilisateurId}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getLocationsByUtilisateur(@PathVariable Long utilisateurId, Pageable pageable) {
            try {
                var page = locationService.getLocationsByUtilisateur(utilisateurId, pageable);
                Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
                return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }


        @Operation(summary = "location the agent", description = "Delete location, it takes input id location")
        @ApiResponses(value = {@ApiResponse(responseCode = "204", description = "No content"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "404", description = "Resource access does not exist"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void deleteAgent(@PathVariable("id") Long id) {
            try {
                locationService.deleteLocation(id);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }