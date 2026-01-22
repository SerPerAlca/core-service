package com.eternum.core.domain.service;

import com.eternum.core.entity.response.CombatSceneDetail;

public interface CombatService {

    CombatSceneDetail getCombatSceneDetail(final Long sceneId, final Integer difficulty);
}
