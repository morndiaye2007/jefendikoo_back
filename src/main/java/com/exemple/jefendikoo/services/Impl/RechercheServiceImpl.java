package com.exemple.jefendikoo.services.Impl;

import com.exemple.jefendikoo.Repositories.ObjetRepositorie;
import com.exemple.jefendikoo.Repositories.UtilisateurRepositorie;
import com.exemple.jefendikoo.entities.QObjetsEntity;
import com.exemple.jefendikoo.entities.QUtilisateurEntity;
import com.exemple.jefendikoo.entities.enums.StatutLocation;
import com.exemple.jefendikoo.mapper.ObjetMapper;
import com.exemple.jefendikoo.mapper.UtilisateurMapper;
import com.exemple.jefendikoo.models.ObjetDTO;
import com.exemple.jefendikoo.models.UtilisateurDTO;
import com.exemple.jefendikoo.services.RechercheService;
import com.querydsl.core.BooleanBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RechercheServiceImpl implements RechercheService {

    private final ObjetRepositorie objetRepository;
    private final UtilisateurRepositorie utilisateurRepository;
    private final ObjetMapper objetMapper;
    private final UtilisateurMapper utilisateurMapper;

    @Override
    public Map<String, Object> rechercherGlobalement(String terme, Pageable pageable) {
        Map<String, Object> resultats = new HashMap<>();
        
        // Recherche d'objets
        Page<ObjetDTO> objets = rechercherObjets(Map.of("terme", terme), pageable);
        resultats.put("objets", objets.getContent());
        
        // Recherche d'utilisateurs
        Page<UtilisateurDTO> utilisateurs = rechercherUtilisateurs(terme, pageable);
        resultats.put("utilisateurs", utilisateurs.getContent());
        
        return resultats;
    }

    @Override
    public Page<ObjetDTO> rechercherObjets(Map<String, String> criteres, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        var qObjet = QObjetsEntity.objetsEntity;
        
        // Recherche par terme (nom, description, catégorie)
        if (criteres.containsKey("terme") && !criteres.get("terme").isEmpty()) {
            String terme = criteres.get("terme");
            BooleanBuilder termeBuilder = new BooleanBuilder();
            termeBuilder.or(qObjet.nom.containsIgnoreCase(terme));
            termeBuilder.or(qObjet.description.containsIgnoreCase(terme));
            termeBuilder.or(qObjet.categorie.containsIgnoreCase(terme));
            booleanBuilder.and(termeBuilder);
        }
        
        // Recherche par catégorie
        if (criteres.containsKey("categorie") && !criteres.get("categorie").isEmpty()) {
            booleanBuilder.and(qObjet.categorie.containsIgnoreCase(criteres.get("categorie")));
        }
        
        // Recherche par prix minimum
        if (criteres.containsKey("prixMin") && !criteres.get("prixMin").isEmpty()) {
            try {
                double prixMin = Double.parseDouble(criteres.get("prixMin"));
                booleanBuilder.and(qObjet.prixUnitaire.goe(prixMin));
            } catch (NumberFormatException e) {
                // Ignorer le filtre si le format est incorrect
            }
        }
        
        // Recherche par prix maximum
        if (criteres.containsKey("prixMax") && !criteres.get("prixMax").isEmpty()) {
            try {
                double prixMax = Double.parseDouble(criteres.get("prixMax"));
                booleanBuilder.and(qObjet.prixUnitaire.loe(prixMax));
            } catch (NumberFormatException e) {
                // Ignorer le filtre si le format est incorrect
            }
        }
        
        // Recherche par statut
        if (criteres.containsKey("statut") && !criteres.get("statut").isEmpty()) {
            try {
                booleanBuilder.and(qObjet.statutLocation.eq(StatutLocation.valueOf(criteres.get("statut"))));
            } catch (Exception e) {
                // Ignorer le filtre si le format est incorrect
            }
        }
        
        return objetRepository.findAll(booleanBuilder, pageable)
                .map(objetMapper::asDto);
    }

    @Override
    public Page<UtilisateurDTO> rechercherUtilisateurs(String terme, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        var qUtilisateur = QUtilisateurEntity.utilisateurEntity;
        
        if (terme != null && !terme.isEmpty()) {
            BooleanBuilder termeBuilder = new BooleanBuilder();
            termeBuilder.or(qUtilisateur.nomComplet.containsIgnoreCase(terme));
            termeBuilder.or(qUtilisateur.email.containsIgnoreCase(terme));
            termeBuilder.or(qUtilisateur.telephone.containsIgnoreCase(terme));
            booleanBuilder.and(termeBuilder);
        }
        
        return utilisateurRepository.findAll(booleanBuilder, pageable)
                .map(utilisateurMapper::asDto);
    }
}