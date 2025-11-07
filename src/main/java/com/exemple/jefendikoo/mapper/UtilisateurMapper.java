package com.exemple.jefendikoo.mapper;

import com.exemple.jefendikoo.entities.LocationsEntity;
import com.exemple.jefendikoo.entities.ObjetsEntity;
import com.exemple.jefendikoo.entities.UtilisateurEntity;
import com.exemple.jefendikoo.models.UtilisateurDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper extends EntityMapper<UtilisateurDTO, UtilisateurEntity> {

    @Override
    //@Mapping(source = "objetsPublies", target = "objetsPubliesId", qualifiedByName = "mapObjetsToIds")
   // @Mapping(source = "locations", target = "locationsId", qualifiedByName = "mapLocationsToIds")
    UtilisateurDTO asDto(UtilisateurEntity entity);

    @Override
  //  @Mapping(source = "objetsPubliesId", target = "objetsPublies", qualifiedByName = "mapIdsToObjets")
   // @Mapping(source = "locationsId", target = "locations", qualifiedByName = "mapIdsToLocations")
    UtilisateurEntity asEntity(UtilisateurDTO dto);

    // ==== Méthodes utilitaires pour MapStruct ====

    @Named("mapObjetsToIds")
    default List<Long> mapObjetsToIds(List<ObjetsEntity> objets) {
        if (objets == null) return null;
        return objets.stream()
                .map(ObjetsEntity::getId)
                .collect(Collectors.toList());
    }

    @Named("mapLocationsToIds")
    default List<Long> mapLocationsToIds(List<LocationsEntity> locations) {
        if (locations == null) return null;
        return locations.stream()
                .map(LocationsEntity::getId)
                .collect(Collectors.toList());
    }

    @Named("mapIdsToObjets")
    default List<ObjetsEntity> mapIdsToObjets(List<Long> ids) {
        if (ids == null) return null;
        return ids.stream()
                .map(id -> {
                    ObjetsEntity objet = new ObjetsEntity();
                    objet.setId(id);
                    return objet;
                })
                .collect(Collectors.toList());
    }

    @Named("mapIdsToLocations")
    default List<LocationsEntity> mapIdsToLocations(List<Long> ids) {
        if (ids == null) return null;
        return ids.stream()
                .map(id -> {
                    LocationsEntity location = new LocationsEntity();
                    location.setId(id);
                    return location;
                })
                .collect(Collectors.toList());
    }
}