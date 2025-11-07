package com.exemple.jefendikoo.controllers;

import com.exemple.jefendikoo.Repositories.Response;
import com.exemple.jefendikoo.models.LoginRequestDTO;
import com.exemple.jefendikoo.models.UtilisateurDTO;
import com.exemple.jefendikoo.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Authentification utilisateur", description = "Authentifie un utilisateur avec son téléphone et mot de passe")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Authentification réussie"),
            @ApiResponse(responseCode = "400", description = "Identifiants invalides")
    })
    @PostMapping("/login")
    public Response<Object> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        try {
            UtilisateurDTO utilisateur = authService.authenticate(
                    loginRequest.getTelephone(),
                    loginRequest.getMotdepasse()
            );
            return Response.ok().setPayload(utilisateur).setMessage("Authentification réussie");
        } catch (Exception e) {
            return Response.badRequest().setMessage(e.getMessage());
        }
    }

    @Operation(summary = "Inscription utilisateur", description = "Crée un nouvel utilisateur")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Inscription réussie"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/register")
    public Response<Object> register(@Valid @RequestBody UtilisateurDTO utilisateurDTO) {
        try {
            UtilisateurDTO created = authService.register(utilisateurDTO);
            return Response.ok().setPayload(created).setMessage("Inscription réussie");
        } catch (Exception e) {
            return Response.badRequest().setMessage(e.getMessage());
        }
    }
}



