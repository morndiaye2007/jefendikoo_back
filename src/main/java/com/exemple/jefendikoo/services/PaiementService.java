package com.exemple.jefendikoo.services;

import com.exemple.jefendikoo.models.PaiementDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface PaiementService {

    PaiementDTO createPaiement(PaiementDTO paiementDTO);
    PaiementDTO updatePaiement(PaiementDTO paiementDTO);
    void deletePaiement(Long id);
    PaiementDTO getPaiement(Long id);
    Page<PaiementDTO> getAllPaiements(Map<String, String> searchParams, Pageable pageable);
    Page<PaiementDTO> getAllPaiementsAgent(Map<String, String> searchParams, Pageable pageable, Long idAgent);

}
