package com.exemple.jefendikoo.services;

import com.exemple.jefendikoo.models.LocationDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface LocationService {
    LocationDTO createLocation(LocationDTO locationDTO);
    LocationDTO updateLocation(LocationDTO locationDTO);
    void deleteLocation(Long id);
    LocationDTO getLocation(Long id);
    Page<LocationDTO> getAllLocations(Map<String, String> searchParams, Pageable pageable);
    Page<LocationDTO> getAllLocationsAgent(Map<String, String> searchParams, Pageable pageable, Long idAgent);
    
    // Nouvelles méthodes
    Page<LocationDTO> getLocationsByStatut(String statut, Pageable pageable);
    Page<LocationDTO> getLocationsByUtilisateur(Long utilisateurId, Pageable pageable);
}