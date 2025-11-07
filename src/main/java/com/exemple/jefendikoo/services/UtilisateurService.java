package com.exemple.jefendikoo.services;

import com.exemple.jefendikoo.entities.enums.RoleType;
import com.exemple.jefendikoo.models.UtilisateurDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface UtilisateurService {
    UtilisateurDTO createUtilisateur(UtilisateurDTO utilisateurDTO) throws InterruptedException;
    UtilisateurDTO updateUtilisateur(UtilisateurDTO utilisateurDTO);
    void deleteUtilisateur(Long id);
    UtilisateurDTO getUtilisateur(Long id);
    Page<UtilisateurDTO> getAllUtilisateurs(Map<String, String> searchParams, Pageable pageable);
    
    // Nouvelles méthodes
    Page<UtilisateurDTO> getUtilisateursByRole(RoleType role, Pageable pageable);
}