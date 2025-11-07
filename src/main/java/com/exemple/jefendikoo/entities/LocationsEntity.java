package com.exemple.jefendikoo.entities;

import com.exemple.jefendikoo.entities.enums.StatutLocation;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="locations")
@Entity
public class LocationsEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dateDebut")
    private Date dateDebut;

    @Column(name = "dateFin")
    private Date dateFin;

    @Column(name = "montantTotal")
    private Long montantTotal;

    @Column(name = "statutLocation")
    private StatutLocation statutLocation;

    @ManyToOne
    @JoinColumn(name = "objet_id")
    private ObjetsEntity objet;

    @ManyToOne
    @JoinColumn(name = "locataire_id")
    private UtilisateurEntity locataire;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL)
    private List<PaiementsEntity> paiements;

}