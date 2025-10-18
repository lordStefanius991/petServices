package it.nesea.nservices.pet.service.impl;

import it.nesea.nservices.pet.dto.PetDto;
import it.nesea.nservices.pet.entity.Pet;
import it.nesea.nservices.pet.mapper.PetMapper;
import it.nesea.nservices.pet.repository.PetRepository;
import it.nesea.nservices.pet.service.PetService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    private final PetMapper petMapper;

    @Override
    @Transactional
    public PetDto create(PetDto dto) {
        log.info("Creazione Pet {}", dto.getName());
        Pet entity = petMapper.toEntity(dto);
        Pet saved = petRepository.save(entity);
        return petMapper.toDto(saved);
    }

    @Override
    @Transactional
    public PetDto update(Long id, PetDto dto) {
        Pet existing = petRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pet non trovato: " + id));
        petMapper.updateEntityFromDto(dto, existing);
        Pet saved = petRepository.save(existing);
        return petMapper.toDto(saved);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!petRepository.existsById(id)) {
            throw new IllegalArgumentException("Pet non trovato: " + id);
        }
        petRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public PetDto getById(Long id) {
        return petRepository.findById(id)
                .map(petMapper::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Pet non trovato: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PetDto> search(PetDto.Species species, String namePart, Integer minAge, Integer maxAge) {
        // converto enum del DTO in enum dell'entity (stessi literal)
        Pet.Species s = (species == null) ? null : Pet.Species.valueOf(species.name());
        return petRepository.findAllByFilters(s, namePart, minAge, maxAge)
                .stream().map(petMapper::toDto).toList();
    }
}
