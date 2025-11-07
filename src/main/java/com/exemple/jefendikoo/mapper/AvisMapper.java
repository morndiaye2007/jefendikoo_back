package com.exemple.jefendikoo.mapper;

import com.exemple.jefendikoo.entities.AvisEntity;
import com.exemple.jefendikoo.models.AvisDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface AvisMapper extends EntityMapper<AvisDTO, AvisEntity> {
    @Override
    @Mapping(source = "cible.id", target = "cibleId")
    AvisDTO asDto(AvisEntity entity);

    @Override
    @Mapping(source = "cibleId", target = "cible.id")
    AvisEntity asEntity(AvisDTO dto);
}
