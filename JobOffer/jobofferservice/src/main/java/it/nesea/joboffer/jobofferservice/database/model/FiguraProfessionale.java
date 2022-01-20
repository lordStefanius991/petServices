package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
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
    @Min(value = 0, message = "valorenegativo.nonpossibile")
    private Integer tariffaMin;
    @Min(value = 0, message = "valorenegativo.nonpossibile")
    private Integer tariffaMax;
    @Valid
    private Set<RisorsaPresentata> risorsaPresentata;

}
