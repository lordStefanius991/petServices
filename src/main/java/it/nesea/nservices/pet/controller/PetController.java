package it.nesea.nservices.pet.controller;

import it.nesea.nservices.pet.dto.PetDto;
import it.nesea.nservices.pet.service.PetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/pets")
@Slf4j
public class PetController {

    @Autowired
    private PetService petService;

    @PostMapping
    public ResponseEntity<PetDto> create(@Valid @RequestBody PetDto dto) {
        log.info("Richiesta creazione Pet {}", dto.getName());
        return ResponseEntity.ok(petService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetDto> update(@PathVariable Long id, @Valid @RequestBody PetDto dto) {
        log.info("Richiesta update Pet id={}", id);
        return ResponseEntity.ok(petService.update(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(petService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        petService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<PetDto>> search(
            @RequestParam(name = "species", required = false) PetDto.Species species,
            @RequestParam(name = "name", required = false) String namePart,
            @RequestParam(name = "minAge", required = false) Integer minAge,
            @RequestParam(name = "maxAge", required = false) Integer maxAge) {
        return ResponseEntity.ok(petService.search(species, namePart, minAge, maxAge));
    }
}
