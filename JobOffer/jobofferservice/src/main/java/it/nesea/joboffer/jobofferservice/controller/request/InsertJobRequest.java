package it.nesea.joboffer.jobofferservice.controller.request;

import it.nesea.joboffer.jobofferservice.service.JobData;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.Valid;

@Getter
@Setter
@ToString
public class InsertJobRequest extends BaseRequest{

    @Valid
    private JobData jobData;

}
