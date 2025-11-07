package com.exemple.jefendikoo.services.Impl;

import com.exemple.jefendikoo.Repositories.LocationRepositorie;
import com.exemple.jefendikoo.entities.QLocationsEntity;
import com.exemple.jefendikoo.entities.enums.StatutLocation;
import com.exemple.jefendikoo.mapper.LocationMapper;
import com.exemple.jefendikoo.models.LocationDTO;
import com.exemple.jefendikoo.services.LocationService;
import com.querydsl.core.BooleanBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {

    private final LocationRepositorie locationRepository;
    private final LocationMapper locationMapper;

    @Override
    public LocationDTO createLocation(LocationDTO locationDTO) {
        var entity = locationMapper.asEntity(locationDTO);
        var entitySave = locationRepository.save(entity);
        return locationMapper.asDto(entitySave);
    }

    @Override
    public LocationDTO updateLocation(LocationDTO locationDTO) {
        var entityUpdate = locationMapper.asEntity(locationDTO);
        var updatedEntity = locationRepository.save(entityUpdate);
        return locationMapper.asDto(updatedEntity);
    }

    @Override
    public void deleteLocation(Long id) {
        if (!locationRepository.existsById(id)) {
            throw new RuntimeException("Location not found");
        }
        locationRepository.deleteById(id);
    }

    @Override
    public LocationDTO getLocation(Long id) {
        var entity = locationRepository.findById(id);
        if (entity.isEmpty()) {
            throw new RuntimeException("Location not found with id: " + id);
        }
        return locationMapper.asDto(entity.get());
    }

    @Override
    public Page<LocationDTO> getAllLocations(Map<String, String> searchParams, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        buildSearch(searchParams, booleanBuilder);
        return locationRepository.findAll(booleanBuilder, pageable)
                .map(locationMapper::asDto);
    }

    @Override
    public Page<LocationDTO> getAllLocationsAgent(Map<String, String> searchParams, Pageable pageable, Long idAgent) {
        var booleanBuilder = new BooleanBuilder();
        var qLocation = QLocationsEntity.locationsEntity;
        booleanBuilder.and(qLocation.id.eq(idAgent));
        buildSearch(searchParams, booleanBuilder);
        return locationRepository.findAll(booleanBuilder, pageable)
                .map(locationMapper::asDto);
    }
    
    @Override
    public Page<LocationDTO> getLocationsByStatut(String statut, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        var qLocation = QLocationsEntity.locationsEntity;
        booleanBuilder.and(qLocation.statutLocation.eq(StatutLocation.valueOf(statut)));
        return locationRepository.findAll(booleanBuilder, pageable)
                .map(locationMapper::asDto);
    }
    
    @Override
    public Page<LocationDTO> getLocationsByUtilisateur(Long utilisateurId, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        var qLocation = QLocationsEntity.locationsEntity;
        booleanBuilder.and(qLocation.locataire.id.eq(utilisateurId));
        return locationRepository.findAll(booleanBuilder, pageable)
                .map(locationMapper::asDto);
    }

    private void buildSearch(Map<String, String> searchParams, BooleanBuilder booleanBuilder) {
        if (Objects.nonNull(searchParams)) {
            var qEntity = QLocationsEntity.locationsEntity;

            // Recherche par statut
            if (searchParams.containsKey("statut")) {
                booleanBuilder.and(qEntity.statutLocation.eq(StatutLocation.valueOf(searchParams.get("statut"))));
            }

            // Recherche par objet
            if (searchParams.containsKey("objetId")) {
                try {
                    Long objetId = Long.parseLong(searchParams.get("objetId"));
                    booleanBuilder.and(qEntity.objet.id.eq(objetId));
                } catch (NumberFormatException e) {
                    // Ignorer le filtre si le format est incorrect
                }
            }
        }
    }
}