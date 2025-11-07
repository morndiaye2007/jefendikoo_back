package com.exemple.jefendikoo.services;

import java.util.Map;

public interface StatistiqueService {
    Map<String, Object> getStatistiquesGlobales();
    Map<String, Object> getStatistiquesUtilisateur(Long utilisateurId);
    Map<String, Object> getStatistiquesObjet(Long objetId);
    
    // Nouvelle méthode
    Map<String, Object> getStatistiquesParRole(Long utilisateurId);
}