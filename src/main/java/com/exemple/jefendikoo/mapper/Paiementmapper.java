package com.exemple.jefendikoo.mapper;

import com.exemple.jefendikoo.entities.LocationsEntity;
import com.exemple.jefendikoo.entities.PaiementsEntity;
import com.exemple.jefendikoo.models.LocationDTO;
import com.exemple.jefendikoo.models.PaiementDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")

public interface Paiementmapper extends EntityMapper<PaiementDTO, PaiementsEntity> {

    @Override
    @Mapping(source = "location.id",target = "locationId")
    PaiementDTO asDto(PaiementsEntity entity);

    @Override
    @Mapping(source = "locationId",target = "location.id")
    PaiementsEntity asEntity(PaiementDTO dto);
}
