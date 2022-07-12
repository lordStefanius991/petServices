package it.nesea.joboffer.jobofferservice.controller.response;

import it.nesea.joboffer.common.json.BaseResponse;
import it.nesea.joboffer.jobofferservice.service.dto.Tipologica;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class ListaCompetenzeResponse extends BaseResponse {

    private List<Tipologica> listaCompetenze;
}
