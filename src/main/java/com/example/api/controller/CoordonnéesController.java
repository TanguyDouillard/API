package com.example.api.controller;

import com.example.api.dto.CoordonnéesDTO;
import com.example.api.service.CoordonnéesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coordonnees")
public class CoordonnéesController {

    private final CoordonnéesService service;

    public CoordonnéesController(CoordonnéesService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CoordonnéesDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoordonnéesDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<CoordonnéesDTO> create(@RequestBody CoordonnéesDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoordonnéesDTO> update(@PathVariable Integer id, @RequestBody CoordonnéesDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}