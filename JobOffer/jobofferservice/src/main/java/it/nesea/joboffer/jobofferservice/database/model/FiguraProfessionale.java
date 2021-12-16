package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;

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
    private Integer tariffaMin;
    private Integer tariffaMax;

    private Set<RisorsaPresentata> risorsaPresentata;
    private String validata;

}
