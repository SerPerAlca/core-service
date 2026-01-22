package com.eternum.core.controller;

import com.eternum.core.domain.service.HeroService;
import com.eternum.core.entity.response.HeroResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/heroes", headers = "Accept=application/json")
public class HeroController {

    private final HeroService heroService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<HeroResponse>> getFullHeroes() {

        return ok(heroService.getFullHeroes());
    }

}
