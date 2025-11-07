package com.exemple.jefendikoo.services;

import com.exemple.jefendikoo.models.AvisDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface AvisService {
    AvisDTO createAvis(AvisDTO avisDTO);
    AvisDTO updateAvis(AvisDTO avisDTO);
    void deleteAvis(Long id);
    AvisDTO getAvis(Long id);
    Page<AvisDTO> getAllAviss(Map<String, String> searchParams, Pageable pageable);
    Page<AvisDTO> getAllAvissAgent(Map<String, String> searchParams, Pageable pageable, Long idAgent);
    
    // Nouvelles méthodes
    Page<AvisDTO> getAvisByUtilisateur(Long utilisateurId, Pageable pageable);
}