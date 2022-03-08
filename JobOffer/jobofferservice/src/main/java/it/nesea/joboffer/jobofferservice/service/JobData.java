package it.nesea.joboffer.jobofferservice.service;

import com.fasterxml.jackson.annotation.JsonIgnore;
import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.database.model.FiguraProfessionale;
import lombok.Getter;
import lombok.Setter;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class JobData {

    private Long version;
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
    @Size(min=1, max = 50, message = "pm.lunghezzaerrata")
    @Pattern(regexp = "(^[a-zA-Z]{1})([a-zA-Z' àèìòù]*)", message = "pm.compilazioneerrata")
    private String pm;
    @Size(max = 500, message = "descrizione.sizesuperata")
    private String descrizioneProgetto;

    @NotNull(message = "risorserichieste.notnull")
    @Min(value = 1 , message = "risorse.minime")
    private Integer risorseRichieste;

    @NotNull(message = "figura.notnull")
    private String figura;
    @NotNull(message = "figuraprofessionale.notnull")
    @Valid
    private List<FiguraProfessionale> listaFigureProfessionali;

    @Size(max = 500, message = "note.sizesuperata")
    private String note;

}
