package com.example.api.mapper;

import com.example.api.dto.ReservationDTO;
import com.example.api.entity.Reservation;

public class ReservationMapper {

    public static ReservationDTO toDTO(Reservation entity) {
        return new ReservationDTO(
                entity.getId(),
                entity.getUtilisateur(),
                entity.getTerrain(),
                entity.getReservation(),
                entity.getDateDebut(),
                entity.getDateFin()
        );
    }

    public static Reservation toEntity(ReservationDTO dto) {
        Reservation entity = new Reservation();
        entity.setId(dto.id());
        entity.setUtilisateur(dto.utilisateur());
        entity.setTerrain(dto.terrain());
        entity.setReservation(dto.reservation());
        entity.setDateDebut(dto.dateDebut());
        entity.setDateFin(dto.dateFin());
        return entity;
    }
}