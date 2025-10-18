package it.nesea.nservices.pet.repository.spec;

import it.nesea.nservices.pet.entity.Pet;
import it.nesea.nservices.pet.entity.Pet.Species;
import org.springframework.data.jpa.domain.Specification;

public final class PetSpecifications {

    private PetSpecifications() {}

    public static Specification<Pet> hasSpecies(Species species) {
        return (root, query, cb) ->
                species == null ? null : cb.equal(root.get("species"), species);
    }

    public static Specification<Pet> nameContainsIgnoreCase(String namePart) {
        return (root, query, cb) -> {
            if (namePart == null || namePart.isBlank()) return null;
            return cb.like(cb.lower(root.get("name")), "%" + namePart.toLowerCase() + "%");
        };
    }

    public static Specification<Pet> ageGte(Integer minAge) {
        return (root, query, cb) ->
                minAge == null ? null : cb.greaterThanOrEqualTo(root.get("age"), minAge);
    }

    public static Specification<Pet> ageLte(Integer maxAge) {
        return (root, query, cb) ->
                maxAge == null ? null : cb.lessThanOrEqualTo(root.get("age"), maxAge);
    }
}
