package it.nesea.nservices.pet.repository;

import it.nesea.nservices.pet.entity.Pet;
import it.nesea.nservices.pet.entity.Pet.Species;
import it.nesea.nservices.pet.repository.spec.PetSpecifications;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long>, JpaSpecificationExecutor<Pet>{

    List<Pet> findBySpecies(Species species);

    List<Pet> findByNameContainingIgnoreCase(String namePart);

    /**
     * Composizione dei filtri lato repository, così il Service resta agnostico da JPA/Specification.
     */
    default List<Pet> findAllByFilters(Pet.Species species,
                                       String namePart,
                                       Integer minAge,
                                       Integer maxAge) {

        Specification<Pet> spec = Specification
                .where(PetSpecifications.hasSpecies(species))
                .and(PetSpecifications.nameContainsIgnoreCase(namePart))
                .and(PetSpecifications.ageGte(minAge))
                .and(PetSpecifications.ageLte(maxAge));

        return findAll(spec);
    }


}
