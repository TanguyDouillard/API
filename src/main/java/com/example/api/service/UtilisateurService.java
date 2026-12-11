package com.example.api.service;

import com.example.api.dto.UtilisateurDTO;
import com.example.api.mapper.UtilisateurMapper;
import com.example.api.entity.Utilisateur;
import com.example.api.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import com.example.api.exception.*;

import java.util.List;

@Service
public class UtilisateurService {

    private final UtilisateurRepository repository;

    public UtilisateurService(UtilisateurRepository repository){
        this.repository = repository;
    }

    public UtilisateurDTO create(UtilisateurDTO dto) {
        if (dto == null || dto.username() == null || dto.username().isBlank()) {
            throw new BadRequestException("Le nom d'utilisateur est obligatoire");
        }
        Utilisateur utilisateur = UtilisateurMapper.toEntity(dto);
        utilisateur.setId(null);
        return UtilisateurMapper.toDTO(repository.save(utilisateur));
    }

    public UtilisateurDTO getById(Integer id) {
        Utilisateur utilisateur = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Utilisateur introuvable"));
        return UtilisateurMapper.toDTO(utilisateur);
    }

    public List<UtilisateurDTO> getAll() {
        return repository.findAll().stream()
                .map(UtilisateurMapper::toDTO)
                .toList();
    }

    public UtilisateurDTO update(Integer id, UtilisateurDTO dto) {
        if (dto == null || dto.username() == null || dto.username().isBlank()) {
            throw new BadRequestException("Le nom d'utilisateur est obligatoire");
        }
        if (!repository.existsById(id)) {
            throw new NotFoundException("Utilisateur introuvable avec l'id : " + id);
        }
        Utilisateur utilisateur = UtilisateurMapper.toEntity(dto);
        utilisateur.setId(id);
        return UtilisateurMapper.toDTO(repository.save(utilisateur));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Utilisateur introuvable avec l'id : " + id);
        }
        repository.deleteById(id);
    }
}
