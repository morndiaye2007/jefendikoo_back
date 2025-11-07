package com.exemple.jefendikoo.entities;

import com.exemple.jefendikoo.entities.enums.StatutLocation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "objet", 
       indexes = {
           @Index(name = "idx_objet_nom", columnList = "nom"),
           @Index(name = "idx_objet_categorie", columnList = "categorie"),
           @Index(name = "idx_objet_proprietaire", columnList = "proprietaire_id"),
           @Index(name = "idx_objet_statut", columnList = "statutLocation")
       })
public class ObjetsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "description")
    private String description;

    @Column(name = "prixUnitaire")
    private double prixUnitaire;

    @Column(name = "image", length = 1000)
    private String image;

    @Column(name = "statutLocation")
    private StatutLocation statutLocation;

    @Column(name = "categorie")
    private String categorie;

//    @ManyToOne
//    @JoinColumn(name = "proprietaire_id", nullable = true)
//    private UtilisateurEntity proprietaire;

    @OneToMany(mappedBy = "objet", cascade = CascadeType.ALL)
    private List<LocationsEntity> locations;
}