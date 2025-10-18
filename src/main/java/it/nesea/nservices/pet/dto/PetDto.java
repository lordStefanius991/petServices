package it.nesea.nservices.pet.dto;


import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PROTECTED)
public class PetDto {
    Long id;

    @NotBlank(message = "name è obbligatorio")
    String name;

    @NotNull(message = "species è obbligatorio (DOG, CAT, RABBIT)")
    Species species;

    @Min(value = 0, message = "age deve essere >= 0")
    Integer age; // opzionale: può essere null

    String ownerName; // opzionale

    // replica dell'enum per non dipendere dall'entity
    public enum Species { DOG, CAT, RABBIT }
}
