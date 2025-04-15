package it.nesea.nservices.joboffer.service;

import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.joboffer.dto.RisorsaPresentataDto;

public interface RisorsaPresentataService {

    RisorsaPresentataDto createRisorsaPresentata(RisorsaPresentataDto risorsaDto, HeaderParams headerParams) throws NservicesException;

    RisorsaPresentataDto updateRisorsaPresentata(Integer id, RisorsaPresentataDto risorsaDto, HeaderParams headerParams) throws NservicesException;

    void deleteRisorsaPresentata(Integer id, HeaderParams headerParams) throws NservicesException;
}