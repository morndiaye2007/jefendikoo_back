package com.exemple.jefendikoo.services.Impl;

import com.exemple.jefendikoo.Repositories.*;
import com.exemple.jefendikoo.entities.ObjetsEntity;
import com.exemple.jefendikoo.entities.UtilisateurEntity;
import com.exemple.jefendikoo.entities.enums.RoleType;
import com.exemple.jefendikoo.models.StatistiqueDTO;
import com.exemple.jefendikoo.services.StatistiqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatistiqueServiceImpl implements StatistiqueService {

    private final ObjetRepositorie objetRepository;
    private final UtilisateurRepositorie utilisateurRepository;
    private final LocationRepositorie locationRepository;
    private final PaiementRepositorie paiementRepository;
    private final AvisRepositories avisRepository;

    @Override
    public Map<String, Object> getStatistiquesGlobales() {
        Map<String, Object> stats = new HashMap<>();
        
        List<StatistiqueDTO> statistiques = new ArrayList<>();
        
        // Statistiques globales
        statistiques.add(new StatistiqueDTO("Total objets", objetRepository.count()));
        statistiques.add(new StatistiqueDTO("Total utilisateurs", utilisateurRepository.count()));
        statistiques.add(new StatistiqueDTO("Total locations", locationRepository.count()));
        statistiques.add(new StatistiqueDTO("Total paiements", paiementRepository.count()));
        statistiques.add(new StatistiqueDTO("Total avis", avisRepository.count()));
        
        // Statistiques de paiements
        Double totalRevenus = paiementRepository.sumAllPaiements();
        statistiques.add(new StatistiqueDTO("Total revenus", totalRevenus != null ? totalRevenus : 0.0, "FCFA"));
        
        // Statistiques des rôles
        statistiques.add(new StatistiqueDTO("Total locataires", utilisateurRepository.countByRole(RoleType.LOCATAIRE)));
        statistiques.add(new StatistiqueDTO("Total prêteurs", utilisateurRepository.countByRole(RoleType.PRETEUR)));
        statistiques.add(new StatistiqueDTO("Total administrateurs", utilisateurRepository.countByRole(RoleType.ADMIN)));
        
        stats.put("statistiques", statistiques);
        return stats;
    }

    @Override
    public Map<String, Object> getStatistiquesUtilisateur(Long utilisateurId) {
        Map<String, Object> stats = new HashMap<>();
        List<StatistiqueDTO> statistiques = new ArrayList<>();
        
        // Vérifier si l'utilisateur existe
        UtilisateurEntity utilisateur = utilisateurRepository.findById(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        
        // Statistiques pour l'utilisateur
        statistiques.add(new StatistiqueDTO("Objets publiés", objetRepository.countByProprietaireId(utilisateurId)));
        statistiques.add(new StatistiqueDTO("Locations effectuées", locationRepository.countByLocataireId(utilisateurId)));
        
        Double totalDepenses = paiementRepository.sumPaiementsByLocataireId(utilisateurId);
        statistiques.add(new StatistiqueDTO("Total dépenses", totalDepenses != null ? totalDepenses : 0.0, "FCFA"));
        
        statistiques.add(new StatistiqueDTO("Note moyenne", utilisateur.getNoteMoyenne()));
        statistiques.add(new StatistiqueDTO("Total avis reçus", avisRepository.countByCibleId(utilisateurId)));
        statistiques.add(new StatistiqueDTO("Rôle", utilisateur.getRole().toString()));
        
        stats.put("statistiques", statistiques);
        stats.put("utilisateur", utilisateur.getNomComplet());
        return stats;
    }

    @Override
    public Map<String, Object> getStatistiquesObjet(Long objetId) {
        Map<String, Object> stats = new HashMap<>();
        List<StatistiqueDTO> statistiques = new ArrayList<>();
        
        // Vérifier si l'objet existe
        ObjetsEntity objet = objetRepository.findById(objetId)
                .orElseThrow(() -> new RuntimeException("Objet non trouvé"));
        
        // Statistiques pour l'objet
        statistiques.add(new StatistiqueDTO("Nom", objet.getNom()));
        statistiques.add(new StatistiqueDTO("Catégorie", objet.getCategorie()));
        statistiques.add(new StatistiqueDTO("Prix unitaire", objet.getPrixUnitaire(), "FCFA"));
        statistiques.add(new StatistiqueDTO("Total locations", locationRepository.countByObjetId(objetId)));
        
        Double revenusGeneres = paiementRepository.sumPaiementsByObjetId(objetId);
        statistiques.add(new StatistiqueDTO("Revenus générés", revenusGeneres != null ? revenusGeneres : 0.0, "FCFA"));
        
        Double noteMoyenne = avisRepository.averageNoteByObjetId(objetId);
        statistiques.add(new StatistiqueDTO("Note moyenne", noteMoyenne != null ? String.format("%.2f", noteMoyenne) : "N/A"));
        
        statistiques.add(new StatistiqueDTO("Total avis", avisRepository.countByCibleId(objetId)));
        
        stats.put("statistiques", statistiques);
        stats.put("objet", objet.getNom());
        return stats;
    }
    
    public Map<String, Object> getStatistiquesParRole(Long utilisateurId) {
        Map<String, Object> stats = new HashMap<>();
        List<StatistiqueDTO> statistiques = new ArrayList<>();
        
        // Vérifier si l'utilisateur existe
        UtilisateurEntity utilisateur = utilisateurRepository.findById(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        
        switch (utilisateur.getRole()) {
            case LOCATAIRE:
                statistiques.add(new StatistiqueDTO("Objets loués", objetRepository.findObjetsLouesParLocataire(utilisateurId, org.springframework.data.domain.Pageable.unpaged()).getNumberOfElements()));
                statistiques.add(new StatistiqueDTO("Locations en cours", locationRepository.countByLocataireId(utilisateurId)));
                break;
                
            case PRETEUR:
                statistiques.add(new StatistiqueDTO("Objets publiés", objetRepository.countByProprietaireId(utilisateurId)));
                statistiques.add(new StatistiqueDTO("Locations de mes objets", locationRepository.countByLocataireId(utilisateurId)));
                Double revenus = paiementRepository.sumPaiementsByLocataireId(utilisateurId);
                statistiques.add(new StatistiqueDTO("Revenus générés", revenus != null ? revenus : 0.0, "FCFA"));
                break;
                
            case ADMIN:
                statistiques.add(new StatistiqueDTO("Total utilisateurs", utilisateurRepository.count()));
                statistiques.add(new StatistiqueDTO("Total objets", objetRepository.count()));
                break;
        }
        
        stats.put("statistiques", statistiques);
        stats.put("utilisateur", utilisateur.getNomComplet());
        stats.put("role", utilisateur.getRole().toString());
        
        return stats;
    }
}