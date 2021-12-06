package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RisorsaPresentata {

    private String nome;
    private String cognome;
    private Integer costo;

    private String conferma;
}
