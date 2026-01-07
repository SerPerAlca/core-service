package com.eternum.core.domain.mapper;

import com.eternum.core.entity.repository.HeroEntity;
import com.eternum.core.entity.response.HeroResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface HeroResponseMapper {

    @Mapping(target = "baseStats", ignore = true)
    @Mapping(target = "specieDescription", source = "speciesType")
    HeroResponse toResponse(HeroEntity entity);
}
