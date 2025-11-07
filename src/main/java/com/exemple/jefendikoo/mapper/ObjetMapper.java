package com.exemple.jefendikoo.mapper;

import com.exemple.jefendikoo.entities.LocationsEntity;
import com.exemple.jefendikoo.entities.ObjetsEntity;
import com.exemple.jefendikoo.mapper.EntityMapper;
import com.exemple.jefendikoo.models.ObjetDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ObjetMapper extends EntityMapper<ObjetDTO, ObjetsEntity> {

    @Override
  //  @Mapping(source = "proprietaire.id", target = "proprietaireId")
    @Mapping(source = "locations", target = "locationsId", qualifiedByName = "mapLocationsToIds")
    ObjetDTO asDto(ObjetsEntity entity);

    @Override
   // @Mapping(source = "proprietaireId", target = "proprietaire.id")
    @Mapping(source = "locationsId", target = "locations", qualifiedByName = "mapIdsToLocations")
    ObjetsEntity asEntity(ObjetDTO dto);

    // ==== Méthodes utilitaires pour MapStruct ====

    @Named("mapLocationsToIds")
    default List<Long> mapLocationsToIds(List<LocationsEntity> locations) {
        if (locations == null) return null;
        return locations.stream()
                .map(LocationsEntity::getId)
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

