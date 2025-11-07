package com.exemple.jefendikoo.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "avis")
public class AvisEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "note")
    private String note;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "dateAvis")
    private Date dateAvis;

    // Relations
    @ManyToOne
    @JoinColumn(name = "auteur_id")
    private UtilisateurEntity auteur;

    @ManyToOne
    @JoinColumn(name = "cible_id")
    private UtilisateurEntity cible;
}
