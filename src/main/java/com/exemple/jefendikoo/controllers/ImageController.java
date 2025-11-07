package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.services.FileStorageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("images")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ImageController {

    private final FileStorageService fileStorageService;
    
    // Types de fichiers autorisés
    private static final List<String> ALLOWED_TYPES = Arrays.asList(
        "image/jpeg", "image/png", "image/gif", "image/webp"
    );

    @Operation(summary = "Upload an image", description = "Upload an image file and return the file name")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Image uploaded successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid file type or upload failed"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Response<Object> uploadImage(@RequestParam("file") MultipartFile file,
                                        @RequestParam(value = "fileName", required = false) String fileName) {
        try {
            // Vérifier si le fichier est vide
            if (file.isEmpty()) {
                return Response.badRequest().setMessage("Le fichier est vide");
            }

            // Vérifier le type de fichier
            if (!ALLOWED_TYPES.contains(file.getContentType())) {
                return Response.badRequest().setMessage("Type de fichier non autorisé. Types autorisés: JPEG, PNG, GIF, WEBP");
            }

            // Vérifier la taille du fichier (max 5MB)
            if (file.getSize() > 5 * 1024 * 1024) {
                return Response.badRequest().setMessage("La taille du fichier dépasse 5MB");
            }

            // Sauvegarder le fichier
            String saved = fileStorageService.save(file, fileName);
            String url = "/api-webService/images/" + saved;
            return Response.ok().setPayload(url).setMessage("Image téléchargée avec succès");
        } catch (Exception e) {
            return Response.badRequest().setMessage("Échec du téléchargement: " + e.getMessage());
        }
    }

    @Operation(summary = "Get an image", description = "Retrieve an image by its file name")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Image retrieved successfully"),
        @ApiResponse(responseCode = "404", description = "Image not found"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{filename:.+}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        try {
            Resource file = fileStorageService.load(filename);
            
            String contentType = "image/jpeg"; // Par défaut
            if (filename.endsWith(".png")) {
                contentType = "image/png";
            } else if (filename.endsWith(".gif")) {
                contentType = "image/gif";
            } else if (filename.endsWith(".webp")) {
                contentType = "image/webp";
            }
            
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + file.getFilename() + "\"")
                    .body(file);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}