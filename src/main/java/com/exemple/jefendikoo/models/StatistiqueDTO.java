package com.exemple.jefendikoo.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatistiqueDTO {
    private String libelle;
    private Object valeur;
    private String unite;
    
    public StatistiqueDTO(String libelle, Object valeur) {
        this.libelle = libelle;
        this.valeur = valeur;
    }
}