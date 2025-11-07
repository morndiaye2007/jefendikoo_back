package com.exemple.jefendikoo.services;

import com.exemple.jefendikoo.models.ObjetDTO;
import com.exemple.jefendikoo.models.UtilisateurDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface RechercheService {
    Map<String, Object> rechercherGlobalement(String terme, Pageable pageable);
    Page<ObjetDTO> rechercherObjets(Map<String, String> criteres, Pageable pageable);
    Page<UtilisateurDTO> rechercherUtilisateurs(String terme, Pageable pageable);
}