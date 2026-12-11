package com.example.api.service;

import com.example.api.dto.TerrainDTO;
import com.example.api.entity.Terrain;
import com.example.api.exception.*;
import com.example.api.mapper.TerrainMapper;
import com.example.api.repository.TerrainRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TerrainService {

    private final TerrainRepository repository;

    public TerrainService(TerrainRepository repository) {
        this.repository = repository;
    }

    public TerrainDTO create(TerrainDTO dto) {
        Terrain terrain = TerrainMapper.toEntity(dto);
        terrain.setId(null);
        return TerrainMapper.toDTO(repository.save(terrain));
    }

    public TerrainDTO getById(Integer id) {
        Terrain terrain = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Terrain introuvable avec l'id : " + id));
        return TerrainMapper.toDTO(terrain);
    }

    public List<TerrainDTO> getAll() {
        return repository.findAll().stream()
                .map(TerrainMapper::toDTO)
                .toList();
    }

    public TerrainDTO update(Integer id, TerrainDTO dto) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Terrain introuvable avec l'id : " + id);
        }
        Terrain terrain = TerrainMapper.toEntity(dto);
        terrain.setId(id);
        return TerrainMapper.toDTO(repository.save(terrain));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Terrain introuvable avec l'id : " + id);
        }
        repository.deleteById(id);
    }
}