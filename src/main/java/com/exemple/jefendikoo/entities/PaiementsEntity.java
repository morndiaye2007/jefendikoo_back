package com.exemple.jefendikoo.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "paiements")
public class PaiementsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant")
    private Double montant;

    @Column(name = "datePaiement")
    private Date datePaiement;

    @Column(name = "moyenPaiement")
    private String moyenPaiement;

    // Relation vers LocationsEntity
    @ManyToOne
    @JoinColumn(name = "location_id")
    private LocationsEntity location;
}
