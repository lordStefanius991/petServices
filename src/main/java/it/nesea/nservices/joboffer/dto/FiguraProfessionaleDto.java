package it.nesea.nservices.joboffer.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PROTECTED)
public class FiguraProfessionaleDto {

    Short id;
    Short anniEsperienza;
    @NotNull(message = "seniority non può essere nulla")
    String seniority;
    @NotNull(message = "localitaLavoro non può essere nulla")
    String localitaLavoro;
    @NotNull(message = "modalitaLavoro non può essere nulla")
    String modalitaLavoro;
    @NotNull(message = "tariffaRichiesta non può essere nulla")
    BigDecimal tariffaRichiesta;
    Set<CompetenzaDto> mustHave;
    Set<CompetenzaDto> niceToHave;
    Short idTipologia;
    String tipologia;
}