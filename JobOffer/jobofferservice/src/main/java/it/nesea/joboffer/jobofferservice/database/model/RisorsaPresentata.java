package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RisorsaPresentata {

    @Size(min=1, message = "nomerisorsa.obbligatorio")
    @NotNull(message = "nomerisorsa.obbligatorio")
    //@Pattern(regexp = "(^[A-Z]{1})([a-zA-Z' àèìòù]*)", message = "nome.compilazioneerrata")
    private String nome;
    @Size(min=1, message = "cognomerisorsa.obbligatorio")
    @NotNull(message = "cognomerisorsa.obbligatorio")
    //@Pattern(regexp = "(^[A-Z]{1})([a-zA-Z' àèìòù]*)", message = "cognome.compilazioneerrata")
    private String cognome;
    @Min(value = 0, message = "valorenegativo.nonpossibile")
    @NotNull(message = "costo.notnull")
    private Integer costo;
    private String validata;
    private String feedback;
}
