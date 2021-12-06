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
    private String figura;
    private Integer anniEsperienza;
    private Seniority seniority;

    @NotNull(message = "knowHow.notnull")
    private Set<String> knowHow;
    private String mustHave;
    private String betterToHave;
    private Set<String> lingue;

    @NotNull(message = "localita.notnull")
    private String localita;

    private Modalita modalita;
    private Integer tariffaRichiesta;

    private Set<RisorsaPresentata> risorsaPresentata;
    private String validata;

}
