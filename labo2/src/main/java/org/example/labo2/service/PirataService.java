package org.example.labo2.service;

import org.example.labo2.dto.PirataDto;
import org.example.labo2.entity.Pirata;

import java.util.List;
import java.util.UUID;

public interface PirataService {
    List<Pirata> findAll();

    Pirata findById(UUID id);

    void deleteById(UUID id);

    Pirata create(PirataDto data);

    Pirata update(UUID id, PirataDto data);
}