package it.nesea.nservices.joboffer.service;

import it.nesea.nservices.common.dto.HeaderParams;
import it.nesea.nservices.common.exception.NservicesException;
import it.nesea.nservices.joboffer.dto.JobDto;

import java.util.List;

public interface JobService {

    JobDto createJob(JobDto jobDto, HeaderParams headerParams) throws NservicesException;

    JobDto updateJob(Integer id, JobDto jobDto, HeaderParams headerParams) throws NservicesException;

    void deleteJob(Integer id, HeaderParams headerParams) throws NservicesException;

    JobDto getJobById(Integer id, HeaderParams headerParams) throws NservicesException;

    List<JobDto> getAllJobsByClientId(Short clientId, HeaderParams headerParams) throws NservicesException;

    List<JobDto> getAllJobsByPriorita(Short prioritaId, HeaderParams headerParams) throws NservicesException;


    List<JobDto> getAllJobsByTipologiaFiguraProfessionale(Short idTipologia, HeaderParams headerParams) throws NservicesException;

}