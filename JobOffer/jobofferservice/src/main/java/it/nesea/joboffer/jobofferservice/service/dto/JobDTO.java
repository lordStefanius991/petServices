package it.nesea.joboffer.jobofferservice.service.dto;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.database.model.FiguraProfessionale;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString
public class JobDTO {

    private Long version;
    private Integer jobId;
    private LocalDate apertura;
    private LocalDate scadenza;
    private String priorita;
    private LocalDate inizioAttivita;
    private LocalDate fineAttivita;
    private Cliente cliente;
    private String pm;
    private String descrizioneProgetto;
    private Integer risorseRichieste;
    private String figura;
    private List<FiguraProfessionale> listaFigureProfessionali;
    private String note;
    private String stato;
    private LocalDateTime dataModifica;

    private int totRisorsePresentate;
    private int totRisorseValidate;

}
