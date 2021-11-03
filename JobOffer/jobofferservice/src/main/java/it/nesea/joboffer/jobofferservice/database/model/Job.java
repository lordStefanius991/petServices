package it.nesea.joboffer.jobofferservice.database.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@ToString
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "job")
public class Job {

    private LocalDate apertura;
    private LocalDate scadenza;
    private String priorita;
    private LocalDate inizioAttivita;
    private LocalDate fineAttivita;
    private String cliente;
    private String pm;
    private String descrizioneProgetto;
    private Integer risorseRichieste;
    private Integer anniEsperienza;
    private String seniority;
    private String figuraProfessionale;
    private String knowHow;
    private String mustHave;
    private String betterToHave;
    private String lingue;
    private String localita;
    private String modalita;
    private Integer tariffaRichiesta;
    private String note;

}
