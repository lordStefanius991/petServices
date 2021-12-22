package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.database.model.User;
import it.nesea.joboffer.jobofferservice.service.dto.JobDTO;

import java.util.List;
import java.util.Optional;

public interface JobService {

    void insertJob(JobData jobData);
    JobListBO getStatoJob(String stato, Integer page, Integer limit, String ordine, String campoDaOrdinare);
    List<Cliente> getAllClienti();
    String modifica(JobData jobData, Integer jobId, String stato);
    void cancellaJob(Integer jobId);

    JobDTO getDetatagliJob(Integer jobId);
}
