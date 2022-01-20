package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RisorsaPresentata {

    private String nome;
    private String cognome;
    @Min(value = 0, message = "valorenegativo.nonpossibile")
    @NotNull(message = "costo.notnull")
    private Integer costo;
    private String validata;
}
