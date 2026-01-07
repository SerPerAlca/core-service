package com.eternum.core.domain.service;

import com.eternum.core.entity.response.HeroResponse;

import java.util.List;

public interface HeroService {

    List<HeroResponse> getFullHeroes();
}
