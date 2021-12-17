package it.nesea.joboffer.jobofferservice.controller.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class ModificaJobResponse extends BaseResponse{

    private String warning;
}
