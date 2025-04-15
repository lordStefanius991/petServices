package it.nesea.nservices.joboffer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FiltroRicercaDto {
    private Short idPriorita;
    private Short idTipologia;
    private List<CompetenzaDto> competenze;
}