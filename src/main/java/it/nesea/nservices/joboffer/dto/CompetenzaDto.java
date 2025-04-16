package it.nesea.nservices.joboffer.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompetenzaDto {
    private Integer idCompetenza;

    @NotBlank(message = "competenza non può essere vuota")
    private String competenza;
}