package it.nesea.joboffer.jobofferservice.controller.response;

import it.nesea.joboffer.common.json.BaseResponse;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class ListaStatiResponse extends BaseResponse {

    private List<String> stati;
}
