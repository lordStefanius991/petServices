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
public class ListaFigureProfResponse extends BaseResponse {

    private List<Tipologica> listaFigureProf;
}
