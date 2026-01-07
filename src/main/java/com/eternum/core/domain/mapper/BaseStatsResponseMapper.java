package com.eternum.core.domain.mapper;

import com.eternum.core.entity.repository.BaseStatsEntity;
import com.eternum.core.entity.response.BaseStatsResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BaseStatsResponseMapper {

    BaseStatsResponse toBaseStatsResponse(BaseStatsEntity entity);

}
