package com.exemple.jefendikoo.models;

import com.exemple.jefendikoo.entities.enums.StatutLocation;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ObjetWithImageDTO {

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    
    @NotBlank(message = "La description est obligatoire")
    private String description;
    
    @Positive(message = "Le prix doit être positif")
    private double prixUnitaire;
    
    @NotBlank(message = "La catégorie est obligatoire")
    private String categorie;

    // Relations
    @NotNull(message = "Le propriétaire est obligatoire")
    private Long proprietaireId;
    
    private StatutLocation statutLocation;
}