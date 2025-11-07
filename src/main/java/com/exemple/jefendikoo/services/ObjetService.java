package com.exemple.jefendikoo.services;

import com.exemple.jefendikoo.entities.enums.StatutLocation;
import com.exemple.jefendikoo.models.ObjetDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;
import java.util.Map;

public interface ObjetService {
    ObjetDTO createObjet(ObjetDTO objetDTO);
    ObjetDTO updateObjet(ObjetDTO objetDTO);
    void deleteObjet(Long id);
    ObjetDTO getObjet(Long id);
    Page<ObjetDTO> getAllObjets(Map<String, String> searchParams, Pageable pageable);

    // Nouvelles méthodes
    Page<ObjetDTO> getObjetsByStatut(StatutLocation statut, Pageable pageable);

    // Méthodes pour la gestion des accès spécifiques
    Page<ObjetDTO> getObjetsLouesParLocataire(Long locataireId, Pageable pageable);
    Page<ObjetDTO> getObjetsVisiblesParPreteur(Long preteurId, Pageable pageable);

    // Méthodes pour la gestion des images
    String saveImage(MultipartFile image);
    ObjetDTO parseObjetDTO(String objetJson);

    // ✅ Corrigée ici
    Page<ObjetDTO> getObjetsDisponibles(Pageable pageable);
}
