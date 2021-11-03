package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import it.nesea.joboffer.jobofferservice.repository.JobRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Slf4j
@Service
@AllArgsConstructor
public class JobServiceImpl implements JobService{

    JobRepository jobRepository;

    @Override
    public void insertJob(JobData jobData) {

        log.debug("<<<<<<<<<< SONO NEL SERVICE E CREO JOB OFFER >>>>>>>>>>>>");
        if(StringUtils.isBlank(jobData.getSeniority()) && jobData.getAnniEsperienza() == null) {
            log.debug("<<<<<<<<<< ERRORE: DEI CAMPI ALTERNATIVI ALMENO UNO SERVE >>>>>>>>>>>>");
        }

        Job newjob = new Job();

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

        log.debug("<<<< SALVO IL JOB CREATO >>>>" + newjob.toString());
        jobRepository.insert(newjob);
    }
}
