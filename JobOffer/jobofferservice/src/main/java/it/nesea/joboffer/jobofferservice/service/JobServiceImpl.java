package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import it.nesea.joboffer.jobofferservice.database.model.FiguraProfessionale;
import it.nesea.joboffer.jobofferservice.database.model.Job;
import it.nesea.joboffer.jobofferservice.database.repository.ClienteRepository;
import it.nesea.joboffer.jobofferservice.database.repository.JobRepository;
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

    private JobRepository jobRepository;
    private JobMapper jobMapper;
    private ClienteRepository clienteRepository;

    @Override
    public void insertJob(JobData jobData) {

        // ERA IL METODO DI CONTROLLO DI UN CAMPO OBBLIGATOIO ALTERNATIVO
        // PRIMA CHE QUEI CAMPI FOSSERO DENTRO UNA LISTA DI FIGURAPROFESSIONALE
//        log.debug("<<<<<<<<<< SONO NEL SERVICE E CREO JOB OFFER >>>>>>>>>>>>");
//        if (jobData.getSeniority() == null && jobData.getAnniEsperienza() == null) {
//            log.debug("<<<<<<<<<< ERRORE: DEI CAMPI ALTERNATIVI ALMENO UNO SERVE >>>>>>>>>>>>");
//        }
        List<FiguraProfessionale> listaFig = jobData.getListaFigureProfessionali().stream().collect(Collectors.toList());
        listaFig.forEach(f -> {
            if(f.getSeniority() == null && f.getAnniEsperienza() == null) {
                log.debug("<<<<<<<<<< ERRORE: DEI CAMPI ALTERNATIVI ALMENO UNO SERVE >>>>>>>>>>>>");
            }
        });

        Job newjob = new Job();
        newjob.setJobId(jobData.getJobId());
        newjob.setApertura(LocalDate.now());
        newjob.setScadenza(jobData.getScadenza());
        newjob.setPriorita(jobData.getPriorita());
        newjob.setInizioAttivita(jobData.getInizioAttivita());
        newjob.setFineAttivita(jobData.getFineAttivita());
        if (clienteRepository.findByNome(jobData.getCliente().getNome()).isPresent()) {
            newjob.setCliente(jobData.getCliente());
        } else {
            clienteRepository.insert(jobData.getCliente());
            newjob.setCliente(jobData.getCliente());
        }
        newjob.setPm(jobData.getPm());
        newjob.setDescrizioneProgetto(jobData.getDescrizioneProgetto());
        newjob.setRisorseRichieste(jobData.getRisorseRichieste());
        newjob.setListaFigureProfessionali(jobData.getListaFigureProfessionali());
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

        jobDTOList = jobPage.get().map(j -> jobMapper.toDto(j))
                .collect(Collectors.toList());

        jobListBO.setListDTO(jobDTOList);

        jobListBO.setTotalElements(jobPage.getTotalElements());
        jobListBO.setTotalPages(jobPage.getTotalPages());
        return jobListBO;
    }


    @Override
    public JobListBO getStatoJob(String stato, Integer page, Integer limit) {
        log.debug("Recupero la lista dei job aperti o chiusi");
        List<JobDTO> jobDTOList;
        JobListBO jobListBO = new JobListBO();
        Pageable p = PageRequest.of(page - 1, limit, Sort.by(Sort.Order.asc("apertura")));
        Page<Job> jobPage = jobRepository.findByStato(stato, p);

        jobDTOList = jobPage.get().map(j -> jobMapper.toDto(j))
                .collect(Collectors.toList());

        jobListBO.setListDTO(jobDTOList);

        jobListBO.setTotalElements(jobPage.getTotalElements());
        jobListBO.setTotalPages(jobPage.getTotalPages());
        return jobListBO;
    }

    @Override
    public List<Cliente> getAllClienti() {
        List<Cliente> listaClienti = clienteRepository.findAll();
        return listaClienti;
    }
}
