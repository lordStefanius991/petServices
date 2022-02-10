package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;

import javax.validation.constraints.*;

@ToString
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RisorsaPresentata {

    @Size(min=1, max = 50, message = "nomerisorsa.sizeerrata")
    @NotNull(message = "nomerisorsa.obbligatorio")
    @Pattern(regexp = "(^[a-zA-Z]{1})([a-zA-Z' àèìòù]*)", message = "nome.compilazioneerrata")
    private String nome;
    @Size(min=1, max = 50, message = "cognomerisorsa.sizeerrata")
    @NotNull(message = "cognomerisorsa.obbligatorio")
    @Pattern(regexp = "(^[a-zA-Z]{1})([a-zA-Z' àèìòù]*)", message = "cognome.compilazioneerrata")
    private String cognome;
    @Min(value = 0, message = "valorenegativo.nonpossibile")
    @Max(value = 1000, message = "costo.maxsuperato")
    @NotNull(message = "costo.notnull")
    private Integer costo;
    private String validata;
    @Size(max = 500, message = "feedback.sizesuperata")
    private String feedback;

    public void setNome(String nome) {
        this.nome = nome.toUpperCase();
    }

    public void setCognome(String cognome) {
        this.cognome = cognome.toUpperCase();
    }

    public void setCosto(Integer costo) {
        this.costo = costo;
    }

    public void setValidata(String validata) {
        this.validata = validata;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback.toUpperCase();
    }
}
