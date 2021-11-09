package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import it.nesea.joboffer.jobofferservice.repository.JobRepository;
import it.nesea.joboffer.jobofferservice.service.dto.JobDTO;
import it.nesea.joboffer.jobofferservice.service.mapper.JobMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@AllArgsConstructor
public class JobServiceImpl implements JobService {

    JobRepository jobRepository;

    @Override
    public void insertJob(JobData jobData) {

        log.debug("<<<<<<<<<< SONO NEL SERVICE E CREO JOB OFFER >>>>>>>>>>>>");
        if (jobData.getSeniority() == null && jobData.getAnniEsperienza() == null) {
            log.debug("<<<<<<<<<< ERRORE: DEI CAMPI ALTERNATIVI ALMENO UNO SERVE >>>>>>>>>>>>");
        }

        Job newjob = new Job();
        //newjob.setId("1");
        newjob.setApertura(LocalDate.now());
        newjob.setScadenza(jobData.getScadenza());
        newjob.setPriorita(jobData.getPriorita());
        newjob.setInizioAttivita(jobData.getInizioAttivita());
        newjob.setFineAttivita(jobData.getFineAttivita());
        newjob.setCliente(jobData.getCliente());
        newjob.setPm(jobData.getPm());
        newjob.setDescrizioneProgetto(jobData.getDescrizioneProgetto());
        newjob.setRisorseRichieste(jobData.getRisorseRichieste());
        newjob.setAnniEsperienza(jobData.getAnniEsperienza());
        newjob.setSeniority(jobData.getSeniority());
        newjob.setFiguraProfessionale(jobData.getFiguraProfessionale());
        newjob.setKnowHow(jobData.getKnowHow());
        newjob.setMustHave(jobData.getMustHave());
        newjob.setBetterToHave(jobData.getBetterToHave());
        newjob.setLingue(jobData.getLingue());
        newjob.setLocalita(jobData.getLocalita());
        newjob.setModalita(jobData.getModalita());
        newjob.setTariffaRichiesta(jobData.getTariffaRichiesta());
        newjob.setNote(jobData.getNote());
        newjob.setStato("A");

        log.debug("<<<< SALVO IL JOB CREATO >>>>" + newjob.toString());
        jobRepository.insert(newjob);
    }

    @Override
    public JobListBO getAllJob(Integer page, Integer limit) {
        log.debug("Recupero la lista dei job");
        List<JobDTO> jobDTOList;
        JobListBO jobListBO = new JobListBO();
        Pageable p = PageRequest.of(page - 1, limit, Sort.by(Sort.Order.asc("apertura")));
        Page<Job> jobPage = jobRepository.findAll(p);
        for (Job job: jobPage
             ) {
            log.debug("Recupero la lista dei job" + job.toString());
        }

        jobDTOList  = jobPage.get().map(JobMapper.mapper::toDto)
                .collect(Collectors.toList());

        jobListBO.setListDTO(jobDTOList);
        jobListBO.setTotalElements(jobPage.getTotalElements());
        jobListBO.setTotalPages(jobPage.getTotalPages());
        return jobListBO;
    }
}
