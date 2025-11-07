package com.exemple.jefendikoo.models;

import com.exemple.jefendikoo.entities.enums.StatutLocation;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LocationDTO {

    private Long id;
    
    @NotNull(message = "La date de début est obligatoire")
    private Date dateDebut;
    
    @NotNull(message = "La date de fin est obligatoire")
    private Date dateFin;
    
    private Double montantTotal;
    private StatutLocation statutLocation;

    // Relations
    @NotNull(message = "L'objet est obligatoire")
    private Long objetId;
    
    @NotNull(message = "Le locataire est obligatoire")
    private Long locataireId;
    
    private List<Long> paiementsId;
}