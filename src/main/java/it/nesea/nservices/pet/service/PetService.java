package it.nesea.nservices.pet.service;

import java.util.List;


import it.nesea.nservices.pet.dto.PetDto;


public interface PetService {
    PetDto create(PetDto dto);
    PetDto update(Long id, PetDto dto);
    void delete(Long id);
    PetDto getById(Long id);
    List<PetDto> search(PetDto.Species species, String namePart, Integer minAge, Integer maxAge);
}
