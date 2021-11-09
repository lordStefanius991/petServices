package it.nesea.joboffer.jobofferservice.service.dto;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.database.model.Modalita;
import it.nesea.joboffer.jobofferservice.database.model.Seniority;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Setter
@ToString
public class JobDTO {

    //private String id;
    private LocalDate apertura;
    private LocalDate scadenza;
    private String priorita;
    private LocalDate inizioAttivita;
    private LocalDate fineAttivita;
    private Cliente cliente;
    private String pm;
    private String descrizioneProgetto;
    private Integer risorseRichieste;
    private Integer anniEsperienza;
    private Seniority seniority;
    private String figuraProfessionale;
    private String knowHow;
    private String mustHave;
    private String betterToHave;
    private String lingue;
    private String localita;
    private Modalita modalita;
    private Integer tariffaRichiesta;
    private String note;
    private String stato;

}
