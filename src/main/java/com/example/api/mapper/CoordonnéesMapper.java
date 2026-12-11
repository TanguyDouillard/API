package com.example.api.mapper;

import com.example.api.dto.CoordonnéesDTO;
import com.example.api.entity.Coordonnées;

public class CoordonnéesMapper {

    public static CoordonnéesDTO toDTO(Coordonnées coordonnées) {
        return new CoordonnéesDTO(
                coordonnées.getId(),
                coordonnées.getLatitude(),
                coordonnées.getLongitude(),
                coordonnées.getTerrainId()
        );
    }

    public static Coordonnées toEntity(CoordonnéesDTO dto) {
        Coordonnées entity = new Coordonnées();
        entity.setId(dto.id());
        entity.setLatitude(dto.latitude());
        entity.setLongitude(dto.longitude());
        entity.setTerrainId(dto.terrainId());
        return entity;
    }
}