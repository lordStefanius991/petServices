package it.nesea.joboffer.jobofferservice.controller.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Getter
@Setter
@ToString
public class ModificaJobRequest extends InsertJobRequest{

    @NotNull(message = "jobid.obbligatorio")
    private Integer jobId;
    private String stato;

}
