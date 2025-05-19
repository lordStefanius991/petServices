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

    String seniority;

    String localitaLavoro;

    String modalitaLavoro;

    BigDecimal tariffaRichiesta;
    Set<CompetenzaDto> mustHave;
    Set<CompetenzaDto> niceToHave;
    Short idTipologia;
    String tipologia;
}