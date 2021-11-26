package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.database.model.FiguraProfessionale;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@ToString
public class JobData {


    private String jobId;

//    @JsonFormat(pattern = "dd/MM/yyyy")
    @Future
    private LocalDate scadenza;

    @NotNull(message = "priorita.notnull")
    private String priorita;

//    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate inizioAttivita;

//    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate fineAttivita;

    @NotNull(message = "cliente.notnull")
    private Cliente cliente;

    @NotNull(message = "pm.notnull")
    private String pm;
    private String descrizioneProgetto;

    @NotNull(message = "risorserichieste.notnull")
    private Integer risorseRichieste;

    private Set<FiguraProfessionale> listaFigureProfessionali;

    private String note;
    private String stato;

}
