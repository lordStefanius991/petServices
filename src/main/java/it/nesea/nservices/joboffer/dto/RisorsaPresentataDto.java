package it.nesea.nservices.joboffer.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PROTECTED)
public class RisorsaPresentataDto {

    Integer id;

    @NotNull(message = "idJob non può essere nullo")
    Integer idJob;

    @NotNull(message = "idUtente non può essere nullo")
    Integer idUtente;

    @NotNull(message = "costo non può essere nullo")
    BigDecimal costo;

    BigDecimal percentualeCorrispondenza;

    Short idFiguraProfessionale;

    String feedback;

    String nome;
    String cognome;
}