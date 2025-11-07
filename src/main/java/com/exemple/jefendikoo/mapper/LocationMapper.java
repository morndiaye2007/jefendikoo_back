package com.exemple.jefendikoo.mapper;

import com.exemple.jefendikoo.entities.LocationsEntity;
import com.exemple.jefendikoo.entities.PaiementsEntity;
import com.exemple.jefendikoo.models.LocationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface LocationMapper extends EntityMapper<LocationDTO, LocationsEntity> {

    @Override
    @Mapping(source = "locataire.id", target = "locataireId")
    @Mapping(source = "paiements", target = "paiementsId", qualifiedByName = "mapPaiementsToIds")
    LocationDTO asDto(LocationsEntity entity);

    @Override
    @Mapping(source = "locataireId", target = "locataire.id")
    @Mapping(source = "paiementsId", target = "paiements", qualifiedByName = "mapIdsToPaiements")
    LocationsEntity asEntity(LocationDTO dto);

    @Named("mapPaiementsToIds")
    default List<Long> mapPaiementsToIds(List<PaiementsEntity> paiements) {
        return paiements == null ? null :
                paiements.stream().map(PaiementsEntity::getId).collect(Collectors.toList());
    }

    @Named("mapIdsToPaiements")
    default List<PaiementsEntity> mapIdsToPaiements(List<Long> ids) {
        return ids == null ? null :
                ids.stream().map(id -> {
                    PaiementsEntity p = new PaiementsEntity();
                    p.setId(id);
                    return p;
                }).collect(Collectors.toList());
    }
}
