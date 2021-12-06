package it.nesea.joboffer.jobofferservice.controller.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PresentaRisorseRequest extends BaseRequest{

    private String jobId;
    private Integer figuraId;
    private String nome;
    private String cognome;
    private Integer costo;

}
