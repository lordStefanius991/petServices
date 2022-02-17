package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;
import java.util.List;
import java.util.Set;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FiguraProfessionale {

    private Integer figuraId;
    private Integer anniEsperienza;
    private String seniority;

    @NotNull(message = "knowHow.notnull")
    private Set<String> knowHow;
    private Set<String> mustHave;
    private Set<String> betterToHave;
    private Set<String> lingue;

    @NotNull(message = "localita.notnull")
    private String localita;

    private String modalita;
    @PositiveOrZero(message = "valorenegativo.nonpossibile")
    @Max(value = 1000, message = "tariffamin.maxsuperato")
    private Integer tariffaMin;
    @PositiveOrZero(message = "valorenegativo.nonpossibile")
    @Max(value = 1000, message = "tariffamax.maxsuperato")
    private Integer tariffaMax;
    @Valid
    private List<RisorsaPresentata> risorsaPresentata;

}
