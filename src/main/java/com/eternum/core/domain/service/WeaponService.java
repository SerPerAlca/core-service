package com.eternum.core.domain.service;

import com.eternum.core.entity.response.WeaponChooseResponse;

import java.util.List;

public interface WeaponService {

    List<WeaponChooseResponse> getStartingWeapons();
}
