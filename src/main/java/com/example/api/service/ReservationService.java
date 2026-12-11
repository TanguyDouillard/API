package com.example.api.service;

import com.example.api.dto.ReservationDTO;
import com.example.api.entity.Reservation;
import com.example.api.exception.*;
import com.example.api.mapper.ReservationMapper;
import com.example.api.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public ReservationDTO create(ReservationDTO dto) {
        Reservation reservation = ReservationMapper.toEntity(dto);
        reservation.setId(null);
        return ReservationMapper.toDTO(repository.save(reservation));
    }

    public ReservationDTO getById(Integer id) {
        Reservation reservation = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Réservation introuvable avec l'id : " + id));
        return ReservationMapper.toDTO(reservation);
    }

    public List<ReservationDTO> getAll() {
        return repository.findAll().stream()
                .map(ReservationMapper::toDTO)
                .toList();
    }

    public ReservationDTO update(Integer id, ReservationDTO dto) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Réservation introuvable avec l'id : " + id);
        }
        Reservation reservation = ReservationMapper.toEntity(dto);
        reservation.setId(id);
        return ReservationMapper.toDTO(repository.save(reservation));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Réservation introuvable avec l'id : " + id);
        }
        repository.deleteById(id);
    }
}