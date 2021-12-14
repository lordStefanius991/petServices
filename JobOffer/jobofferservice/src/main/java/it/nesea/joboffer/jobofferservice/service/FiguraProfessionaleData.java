package it.nesea.joboffer.jobofferservice.service;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.util.Set;

@Getter
@Setter
@ToString
public class FiguraProfessionaleData {

    private Integer figuraId;
    private String figura;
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
    private Integer tariffaRichiesta;

}
