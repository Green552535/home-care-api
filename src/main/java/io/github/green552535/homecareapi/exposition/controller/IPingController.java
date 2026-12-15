package io.github.green552535.homecareapi.exposition.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@RequestMapping("/api/ping")
public interface IPingController {
    @GetMapping
    ResponseEntity<Map<String, String>> find();

}
