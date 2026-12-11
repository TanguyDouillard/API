package com.example.api.mapper;

import com.example.api.dto.TerrainDTO;
import com.example.api.entity.Terrain;

public class TerrainMapper {

    public static TerrainDTO toDTO(Terrain terrain) {
        return new TerrainDTO(
                terrain.getId(),
                terrain.getNom(),
                terrain.getQuantite(),
                terrain.getDescription()
        );
    }

    public static Terrain toEntity(TerrainDTO dto) {
        Terrain entity = new Terrain();
        entity.setId(dto.id());
        entity.setNom(dto.nom());
        entity.setQuantite(dto.quantite());
        entity.setDescription(dto.description());
        return entity;
    }
}