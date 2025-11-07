package com.exemple.jefendikoo.models;

import com.exemple.jefendikoo.entities.enums.RoleType;
import com.exemple.jefendikoo.entities.enums.SexType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UtilisateurDTO {

    private Long id;
    
    @NotBlank(message = "Le nom complet est obligatoire")
    private String nomComplet;
    
    @NotBlank(message = "Le téléphone est obligatoire")
    private String telephone;
    
    @NotBlank(message = "Le mot de passe est obligatoire")
    private String motdepasse;
    
    private String photoProfil;
    private String noteMoyenne;
    
    @Email(message = "L'email doit être valide")
    private String email;
    
    private SexType sexType;
    
    private RoleType role;

    // Relations
    private List<Long> objetsPubliesId;
    private List<Long> locationsId;
}