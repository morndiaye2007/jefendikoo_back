package com.exemple.jefendikoo.models;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaiementDTO {

    private Long id;
    
    @Positive(message = "Le montant doit être positif")
    private Double montant;
    
    private Date datePaiement;
    
    private String moyenPaiement;

    // Relation vers LocationsEntity
    @NotNull(message = "La location est obligatoire")
    private Long locationId;
}