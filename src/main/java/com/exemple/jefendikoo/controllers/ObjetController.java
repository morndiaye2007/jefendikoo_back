package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.entities.enums.StatutLocation;
import com.exemple.jefendikoo.models.ObjetDTO;
import com.exemple.jefendikoo.models.ObjetWithImageDTO;
import com.exemple.jefendikoo.services.ObjetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("objets")
@RequiredArgsConstructor
@CrossOrigin("*")


public class ObjetController {



        private final ObjetService objetService;

        @Operation(summary = "Create objet", description = "this endpoint takes input objet and saves it")
        @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @PostMapping()
        @ResponseStatus(HttpStatus.CREATED)
        public Response<Object> createObjet(@Valid @RequestBody ObjetDTO objetDTO) {
            try {
                var dto = objetService.createObjet(objetDTO);
                dto.setStatutLocation(StatutLocation.LIBRE);
                return Response.ok().setPayload(dto).setMessage("Objet créé");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }
        
        @Operation(summary = "Create objet with image", description = "Create an objet with an image file upload")
        @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Success"),
            @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"),
            @ApiResponse(responseCode = "500", description = "Internal server error during request processing")
        })
        @PostMapping("/with-image")
        @ResponseStatus(HttpStatus.CREATED)
        public Response<Object> createObjetWithImage(
                @RequestParam("objet") String objetJson,
                @RequestParam(value = "image", required = false) MultipartFile image) {
            try {
                // Convertir le JSON en ObjetDTO
                ObjetDTO objetDTO = objetService.parseObjetDTO(objetJson);
                
                // Si une image est fournie, la sauvegarder
                if (image != null && !image.isEmpty()) {
                    String imageFileName = objetService.saveImage(image);
                    objetDTO.setImage(imageFileName);
                }
                
                var dto = objetService.createObjet(objetDTO);
                dto.setStatutLocation(StatutLocation.LIBRE);
                return Response.ok().setPayload(dto).setMessage("Objet créé avec image");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }

        @PutMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> updateObjet(@Parameter(name = "id", description = "the objet id to updated") @PathVariable("id") Long id, @Valid @RequestBody ObjetDTO objetDTO) {
            objetDTO.setId(id);
            try {
                var dto = objetService.updateObjet(objetDTO);
                return Response.ok().setPayload(dto).setMessage("objet modifié");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }

        }

        @Operation(summary = "Read the objet", description = "This endpoint is used to read objet, it takes input id objet")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "404", description = "Resource access does not exist"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getObjet(@Parameter(name = "id", description = "the type objet id to valid") @PathVariable Long id) {
            try {
                var dto = objetService.getObjet(id);
                return Response.ok().setPayload(dto).setMessage("objet trouvé");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }

        @Operation(summary = "Read all Budget", description = "It takes input param of the page and returns this list related")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/all")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getAllObjets(@RequestParam Map<String, String> searchParams, Pageable pageable) {
            var page = objetService.getAllObjets(searchParams, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
        }


        @Operation(summary = "delete the objet", description = "Delete objet, it takes input id objet")
        @ApiResponses(value = {@ApiResponse(responseCode = "204", description = "No content"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "404", description = "Resource access does not exist"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void deleteObjet(@PathVariable("id") Long id) {
            try {
                objetService.deleteObjet(id);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        
        @Operation(summary = "Get objets by statut", description = "Get all objets with a specific statut")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/statut/{statut}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getObjetsByStatut(@PathVariable StatutLocation statut, Pageable pageable) {
            try {
                var page = objetService.getObjetsByStatut(statut, pageable);
                Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
                return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }
        
        @Operation(summary = "Get objets loués par un locataire", description = "Get all objets rented by a specific locataire")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/loues-par-locataire/{locataireId}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getObjetsLouesParLocataire(@PathVariable Long locataireId, Pageable pageable) {
            try {
                var page = objetService.getObjetsLouesParLocataire(locataireId, pageable);
                Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
                return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }
        
        @Operation(summary = "Get objets visibles par un prêteur", description = "Get all objets visible to a specific prêteur (only his own objects)")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/visibles-par-preteur/{preteurId}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getObjetsVisiblesParPreteur(@PathVariable Long preteurId, Pageable pageable) {
            try {
                var page = objetService.getObjetsVisiblesParPreteur(preteurId, pageable);
                Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
                return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }
        
        @Operation(summary = "Get objets disponibles", description = "Get all objets with statut LIBRE (available for rent)")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/disponibles")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getObjetsDisponibles(Pageable pageable) {
            try {
                var page = objetService.getObjetsDisponibles(pageable);
                Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
                return Response.ok().setPayload(page.getClass()).setMetadata(metadata)
                        .setMessage("Objets disponibles récupérés avec succès");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }


    }