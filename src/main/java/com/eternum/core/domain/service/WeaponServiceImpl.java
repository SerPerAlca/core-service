package com.eternum.core.domain.service;

import com.eternum.core.database.repository.WeaponRepository;
import com.eternum.core.domain.mapper.WeaponChooseResponseMapper;
import com.eternum.core.entity.model.StartingWeaponsModel;
import com.eternum.core.entity.response.WeaponChooseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WeaponServiceImpl implements WeaponService {

    private static final List<Long> STARTING_WEAPONS = List.of(
            8L, // ARCO DESGASTADO
            9L, // BASTÓN VIEJO
            10L, // DAGA DESGASTADA
            11L, // ESPADA ROMA
            12L, // HACHA DESGASTADA
            13L, // MANDOBLE ROMO
            14L // PISTOLA VIEJA
    );

    private final WeaponRepository weaponRepository;

    private final WeaponChooseResponseMapper weaponChooseResponseMapper;

    @Override
    public List<WeaponChooseResponse> getStartingWeapons() {

        final List<StartingWeaponsModel> weapons = this.weaponRepository.getStartingWeapons(STARTING_WEAPONS);

        return this.weaponChooseResponseMapper.toWeaponChooseResponseList(weapons);
    }
}
