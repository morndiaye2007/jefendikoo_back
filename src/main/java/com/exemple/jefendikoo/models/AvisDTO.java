package com.exemple.jefendikoo.models;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AvisDTO {

    private Long id;
    
    @Min(value = 1, message = "La note doit être entre 1 et 5")
    @Max(value = 5, message = "La note doit être entre 1 et 5")
    private String note;
    
    @NotBlank(message = "Le commentaire est obligatoire")
    private String commentaire;
    
    private Date dateAvis;

    // Relations
    @NotNull(message = "L'auteur est obligatoire")
    private Long auteurId;
    
    @NotNull(message = "La cible est obligatoire")
    private Long cibleId;
}