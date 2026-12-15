package io.github.green552535.homecareapi.exposition.controller.impl;

import io.github.green552535.homecareapi.exposition.controller.IPingController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PingControllerImpl implements IPingController {
    @Override
    public ResponseEntity<Map<String, String>> find() {
        return ResponseEntity
                .ok(Map.of("status", "UP"));
    }
}
