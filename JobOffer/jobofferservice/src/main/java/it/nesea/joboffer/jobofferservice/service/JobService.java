package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;

import java.util.List;

public interface JobService {

    /**
     * questo metodo richiede in entrata un oggetto JobData e salva nel db una documento Job
     */
    void insertJob(JobData jobData);

    JobListBO getAllJob(Integer page, Integer limit);
    JobListBO getStatoJob(String stato, Integer page, Integer limit);
    List<Cliente> getAllClienti();
    void modificaPresentaRisorse(String jobId, Integer figuraId, String nome, String cognome, Integer costo);

}