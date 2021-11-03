package it.nesea.joboffer.jobofferservice.service;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Getter
@Setter
@ToString
public class JobData {

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Future
    private LocalDate scadenza;

    @NotNull(message = "priorita.notnull")
    private String priorita;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate inizioAttivita;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate fineAttivita;

    @NotNull(message = "cliente.notnull")
    private String cliente;

    @NotNull(message = "pm.notnull")
    private String pm;
    private String descrizioneProgetto;

    @NotNull(message = "risorserichieste.notnull")
    private Integer risorseRichieste;
    private Integer anniEsperienza;
    private String seniority;

    @NotNull(message = "figuraprofessionale.notnull")
    private String figuraProfessionale;

    @NotNull(message = "knowHow.notnull")
    private String knowHow;
    private String mustHave;
    private String betterToHave;
    private String lingue;

    @NotNull(message = "localita.notnull")
    private String localita;

    private String modalita;
    private Integer tariffaRichiesta;
    private String note;

}
