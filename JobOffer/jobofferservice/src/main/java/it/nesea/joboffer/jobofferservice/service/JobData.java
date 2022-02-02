package it.nesea.joboffer.jobofferservice.service;

import com.fasterxml.jackson.annotation.JsonIgnore;
import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.database.model.FiguraProfessionale;
import lombok.Getter;
import lombok.Setter;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class JobData {

    private String scadenza;

    @JsonIgnore
    private LocalDate scadenzaLD;


    @NotNull(message = "priorita.notnull")
    private String priorita;

    private String inizioAttivita;

    @JsonIgnore
    private LocalDate inizioAttivitaLD;

    private String fineAttivita;

    @JsonIgnore
    private LocalDate fineAttivitaLD;

    @NotNull(message = "cliente.notnull")
    @Valid
    private Cliente cliente;

    @NotNull(message = "pm.notnull")
    private String pm;
    private String descrizioneProgetto;

    @NotNull(message = "risorserichieste.notnull")
    @Min(value = 1 , message = "risorse.minime")
    private Integer risorseRichieste;

    @NotNull(message = "figura.notnull")
    private String figura;
    @NotNull(message = "figuraprofessionale.notnull")
    @Valid
    private List<FiguraProfessionale> listaFigureProfessionali;

    private String note;



}
