package com.eternum.core.controller;

import com.eternum.core.domain.service.CombatService;
import com.eternum.core.entity.response.CombatSceneDetail;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.ResponseEntity.ok;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/combats", headers = "Accept=application/json")
public class CombatController {

    private static final String BY_SCENE_MAPPING = "/scenes/{sceneId}";

    private final CombatService combatService;

    @GetMapping(value = BY_SCENE_MAPPING, produces = "application/json")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CombatSceneDetail> getCombatSceneDetail(
            @PathVariable(value = "sceneId") final Long sceneId,
            @RequestParam(value = "difficulty", required = false, defaultValue = "1") final Integer difficulty) {

        return ok(this.combatService.getCombatSceneDetail(sceneId, difficulty));
    }
}
