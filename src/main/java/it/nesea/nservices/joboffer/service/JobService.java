package it.nesea.nservices.joboffer.service;

import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.joboffer.dto.*;

import java.util.List;

public interface JobService {

    JobDto createJob(JobDto jobDto, HeaderParams headerParams) throws NservicesException;

    JobDto updateJob(Integer id, JobDto jobDto, HeaderParams headerParams) throws NservicesException;

    void deleteJob(Integer id, HeaderParams headerParams) throws NservicesException;

    JobDto getJobById(Integer id, HeaderParams headerParams) throws NservicesException;

    List<JobDto> searchJobsByFilters(Short prioritaId, Short idTipologia, List<CompetenzaDto> competenze,
                                     HeaderParams headerParams) throws NservicesException;

    List<TipologiaFiguraProfessionaleDto> findAllTipologiaFiguraProfessionale(HeaderParams headerParams) throws NservicesException;
    List<PrioritaDto> findAllPriorita(HeaderParams headerParams) throws NservicesException;
    List<StatoDto> findAllStato(HeaderParams headerParams) throws NservicesException;


}