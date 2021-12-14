package it.nesea.joboffer.jobofferservice.controller.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ModificaJobRequest extends InsertJobRequest{

    public Integer jobId;
    private String stato;

}
