package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.models.AvisDTO;
import com.exemple.jefendikoo.services.AvisService;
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
@RequestMapping("avis")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AvisController {

        private final AvisService avisService;

        @Operation(summary = "Create avis", description = "this endpoint takes input avis and saves it")
        @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @PostMapping()
        @ResponseStatus(HttpStatus.CREATED)
        public Response<Object> createAvis(@Valid @RequestBody AvisDTO avisDTO) {
            try {
                var dto = avisService.createAvis(avisDTO);
                return Response.ok().setPayload(dto).setMessage("avis créé");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }

        @PutMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> updateAvis(@Parameter(name = "id", description = "the avis id to updated") @PathVariable("id") Long id, @Valid @RequestBody AvisDTO avisDTO) {
            avisDTO.setId(id);
            try {
                var dto = avisService.updateAvis(avisDTO);
                return Response.ok().setPayload(dto).setMessage("avis modifié");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }

        }

        @Operation(summary = "Read the avis", description = "This endpoint is used to read avis, it takes input id avis")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "404", description = "Resource access does not exist"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/{id}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getAvis(@Parameter(name = "id", description = "the type avis id to valid") @PathVariable Long id) {
            try {
                var dto = avisService.getAvis(id);
                return Response.ok().setPayload(dto).setMessage("avis trouvé");
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }

        @Operation(summary = "Read all Budget", description = "It takes input param of the page and returns this list related")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/all")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getAllAviss(@RequestParam Map<String, String> searchParams, Pageable pageable) {
            var page = avisService.getAllAviss(searchParams, pageable);
            Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
        }

        @Operation(summary = "Read all Budget", description = "It takes input param of the page and returns this list related")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/all-avis-agent")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getAllPostesAgent(@RequestParam Map<String, String> searchParams, Pageable pageable, @RequestParam("idAgent") Long idAgent) {
            var page = avisService.getAllAvissAgent(searchParams, pageable, idAgent);
            Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
            return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
        }
        
        @Operation(summary = "Get avis by utilisateur", description = "Get all avis for a specific utilisateur")
        @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Success"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @GetMapping("/utilisateur/{utilisateurId}")
        @ResponseStatus(HttpStatus.OK)
        public Response<Object> getAvisByUtilisateur(@PathVariable Long utilisateurId, Pageable pageable) {
            try {
                var page = avisService.getAvisByUtilisateur(utilisateurId, pageable);
                Response.PageMetadata metadata = Response.PageMetadata.builder().number(page.getNumber()).totalElements(page.getTotalElements()).size(page.getSize()).totalPages(page.getTotalPages()).build();
                return Response.ok().setPayload(page.getContent()).setMetadata(metadata);
            } catch (Exception ex) {
                return Response.badRequest().setMessage(ex.getMessage());
            }
        }


        @Operation(summary = "avis the agent", description = "Delete avis, it takes input id avis")
        @ApiResponses(value = {@ApiResponse(responseCode = "204", description = "No content"), @ApiResponse(responseCode = "400", description = "Request sent by the client was syntactically incorrect"), @ApiResponse(responseCode = "404", description = "Resource access does not exist"), @ApiResponse(responseCode = "500", description = "Internal server error during request processing")})
        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void deleteAgent(@PathVariable("id") Long id) {
            try {
                avisService.deleteAvis(id);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }