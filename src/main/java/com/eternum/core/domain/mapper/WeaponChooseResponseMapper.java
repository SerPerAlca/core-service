package com.eternum.core.domain.mapper;

import com.eternum.core.entity.model.StartingWeaponsModel;
import com.eternum.core.entity.response.WeaponChooseResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WeaponChooseResponseMapper {

    List<WeaponChooseResponse> toWeaponChooseResponseList(List<StartingWeaponsModel> sources);

    WeaponChooseResponse toWeaponChooseResponse(StartingWeaponsModel source);
}
