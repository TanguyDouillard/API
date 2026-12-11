package com.example.api.service;

import com.example.api.dto.CoordonnéesDTO;
import com.example.api.entity.Coordonnées;
import com.example.api.exception.*;
import com.example.api.mapper.CoordonnéesMapper;
import com.example.api.repository.CoordonnéesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoordonnéesService {

    private final CoordonnéesRepository repository;

    public CoordonnéesService(CoordonnéesRepository repository) {
        this.repository = repository;
    }

    public CoordonnéesDTO create(CoordonnéesDTO dto) {
        Coordonnées coordonnées = CoordonnéesMapper.toEntity(dto);
        coordonnées.setId(null);
        return CoordonnéesMapper.toDTO(repository.save(coordonnées));
    }

    public CoordonnéesDTO getById(Integer id) {
        Coordonnées coordonnées = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Coordonnées introuvables avec l'id : " + id));
        return CoordonnéesMapper.toDTO(coordonnées);
    }

    public List<CoordonnéesDTO> getAll() {
        return repository.findAll().stream()
                .map(CoordonnéesMapper::toDTO)
                .toList();
    }

    public CoordonnéesDTO update(Integer id, CoordonnéesDTO dto) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Coordonnées introuvables avec l'id : " + id);
        }
        Coordonnées coordonnées = CoordonnéesMapper.toEntity(dto);
        coordonnées.setId(id);
        return CoordonnéesMapper.toDTO(repository.save(coordonnées));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Coordonnées introuvables avec l'id : " + id);
        }
        repository.deleteById(id);
    }
}