package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.service.dto.JobDTO;
import it.nesea.joboffer.jobofferservice.service.dto.JobFilterData;
import it.nesea.joboffer.jobofferservice.service.dto.Tipologica;

import java.util.List;

public interface JobService {

    void insertJob(JobData jobData);
    JobListBO getStatoJob(String stato, Integer page, Integer limit, String ordine, String campoDaOrdinare, JobFilterData jobFilterData);
    List<Cliente> getAllClienti();
    String modifica(JobData jobData, Integer jobId, String stato);
    void cancellaJob(Integer jobId);
    JobDTO getDetatagliJob(Integer jobId);
    List<String> getAllLocalita();

    List<String> getAllStati();

    List<Tipologica> getAllCompetenze();

    List<Tipologica> getAllFigure();
}
