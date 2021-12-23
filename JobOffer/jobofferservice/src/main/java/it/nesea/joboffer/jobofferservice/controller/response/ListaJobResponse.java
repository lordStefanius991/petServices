package it.nesea.joboffer.jobofferservice.controller.response;

import it.nesea.joboffer.common.json.BaseResponse;
import it.nesea.joboffer.jobofferservice.service.JobListBO;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ListaJobResponse extends BaseResponse {

    private JobListBO jobListBO;

}
