package com.exemple.jefendikoo.entities;

import com.exemple.jefendikoo.entities.enums.RoleType;
import com.exemple.jefendikoo.entities.enums.SexType;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "utilisateurs",
       indexes = {
           @Index(name = "idx_utilisateur_telephone", columnList = "telephone"),
           @Index(name = "idx_utilisateur_email", columnList = "email")
       })
public class UtilisateurEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom_complet")
    private String nomComplet;

    @Column(name = "telephone", unique = true, nullable = false)
    private String telephone;

    @Column(name = "mot_de_passe")
    private String motdepasse;

    @Column(name = "photoProfil")
    private String photoProfil;

    @Column(name = "noteMoyenne")
    private String noteMoyenne;

    @Column(name = "email")
    private String email;

    @Column(name = "sexe")
    private SexType sexType;
    
    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private RoleType role;

    // Relations
//    @OneToMany(mappedBy = "proprietaire", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<ObjetsEntity> objetsPublies;

    @OneToMany(mappedBy = "locataire", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LocationsEntity> locations;
}