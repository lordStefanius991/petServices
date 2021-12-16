package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.service.dto.JobDTO;

import java.util.List;

public interface JobService {

    /**
     * questo metodo richiede in entrata un oggetto JobData e salva nel db una documento Job
     */
    void insertJob(JobData jobData);

    JobListBO getAllJob(Integer page, Integer limit);
    JobListBO getStatoJob(String stato, Integer page, Integer limit, String ordine, String campoDaOrdinare);
    List<Cliente> getAllClienti();
    void modifica(JobData jobData, Integer jobId, String stato);
    void cancellaJob(Integer jobId);

    JobDTO getDetatagliJob(Integer jobId);
}