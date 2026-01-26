package com.eternum.core.controller;

import com.eternum.core.domain.service.WeaponService;
import com.eternum.core.entity.response.WeaponChooseResponse;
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
@RequestMapping(value = "/weapons", headers = "Accept=application/json")
public class WeaponController {

    private static final String STARTING_MAPPING = "/starting";

    private final WeaponService weaponService;

    @GetMapping(value = STARTING_MAPPING, produces = "application/json")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<WeaponChooseResponse>> getStartingWeapons() {

        return ok(this.weaponService.getStartingWeapons());
    }
}
