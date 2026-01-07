package com.eternum.core.domain.service;

import com.eternum.core.database.repository.BaseStatsRepository;
import com.eternum.core.database.repository.HeroRepository;
import com.eternum.core.database.repository.HeroSkillWeaponRepository;
import com.eternum.core.database.repository.WeaponTypeRepository;
import com.eternum.core.domain.mapper.BaseStatsResponseMapper;
import com.eternum.core.domain.mapper.HeroResponseMapper;
import com.eternum.core.entity.model.WeaponTypeHeroModel;
import com.eternum.core.entity.repository.BaseStatsEntity;
import com.eternum.core.entity.repository.HeroEntity;
import com.eternum.core.entity.response.BaseStatsResponse;
import com.eternum.core.entity.response.HeroResponse;
import com.eternum.core.entity.response.WeaponsTypeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;

@Service
@RequiredArgsConstructor
public class HeroServiceImpl implements HeroService {

    private final HeroRepository heroRepository;
    private final BaseStatsRepository baseStatsRepository;
    private final WeaponTypeRepository weaponTypeRepository;
    private final HeroSkillWeaponRepository heroSkillWeaponRepository;

    private final HeroResponseMapper heroResponseMapper;
    private final BaseStatsResponseMapper baseStatsResponseMapper;

    @Override
    public List<HeroResponse> getFullHeroes() {

        final List<HeroEntity> heroes = this.heroRepository.findAll();
        final List<WeaponTypeHeroModel> weaponSkills = this.heroSkillWeaponRepository.findAllWeaponTypesWithHeroCode();

        final Set<Long> statsIds = heroes.stream()
                .map(HeroEntity::getBaseStatsId)
                .collect(Collectors.toSet());

        final Map<Long, BaseStatsResponse> statsMap = this.baseStatsRepository.findAllById(statsIds).stream()
                .collect(Collectors.toMap(
                        BaseStatsEntity::getId,
                        baseStatsResponseMapper::toBaseStatsResponse
                ));

        final Map<String, List<WeaponsTypeResponse>> weaponsByHero = weaponSkills.stream()
                .collect(groupingBy(
                        WeaponTypeHeroModel::getHeroCode,
                        mapping(weapon -> WeaponsTypeResponse.builder()
                                        .code(weapon.getCode())
                                        .description(weapon.getDescription())
                                        .build(),
                                Collectors.toList())
                ));

        return heroes.stream()
                .map(heroEntity -> {
                    final HeroResponse response = this.heroResponseMapper.toResponse(heroEntity);

                    return response.toBuilder()
                            .baseStats(statsMap.get(heroEntity.getBaseStatsId()))
                            .weaponsTypes(weaponsByHero.getOrDefault(heroEntity.getCode(), List.of()))
                            .build();
                })
                .toList();
    }
}
