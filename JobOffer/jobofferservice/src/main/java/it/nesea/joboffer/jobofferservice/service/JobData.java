package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.database.model.FiguraProfessionale;
import lombok.Getter;
import lombok.Setter;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
public class JobData {

    private LocalDate scadenza;

    @NotNull(message = "priorita.notnull")
    private String priorita;

    private LocalDate inizioAttivita;

    private LocalDate fineAttivita;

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
    private Set<FiguraProfessionale> listaFigureProfessionali;

    private String note;

}
