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
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@AllArgsConstructor
public class JobServiceImpl extends ServiceBase implements JobService {

    private JobRepository jobRepository;
    private JobMapper jobMapper;
    private ClienteRepository clienteRepository;

    @Override
    public void insertJob(JobData jobData) {

        validazioni(jobData);

        Job newjob = new Job();

        newjob.setJobId(jobRepository.findAll().size() + 1);
        newjob.setApertura(LocalDate.now());
        newjob.setScadenza(jobData.getScadenza());
        newjob.setPriorita(jobData.getPriorita());
        newjob.setInizioAttivita(jobData.getInizioAttivita());
        newjob.setFineAttivita(jobData.getFineAttivita());
        Cliente cliente = new Cliente();
        cliente.setId(jobData.getCliente().getId());
        cliente.setNome(jobData.getCliente().getNome().toUpperCase());
        if (clienteRepository.findByNome(cliente.getNome()).isPresent()) {
            newjob.setCliente(cliente);
        } else {
            clienteRepository.insert(cliente);
            newjob.setCliente(cliente);
        }
        newjob.setPm(jobData.getPm());
        newjob.setDescrizioneProgetto(jobData.getDescrizioneProgetto());
        newjob.setRisorseRichieste(jobData.getRisorseRichieste());
        newjob.setFigura(jobData.getFigura());
        newjob.setListaFigureProfessionali(jobData.getListaFigureProfessionali());
        newjob.setNote(jobData.getNote());
        newjob.setStato("A");

        jobRepository.insert(newjob);
    }

    private void validazioni(JobData jobData) {
        List<FiguraProfessionale> listaFig = jobData.getListaFigureProfessionali().stream().collect(Collectors.toList());
        listaFig.forEach(f -> {
            if (f.getSeniority() == null && f.getAnniEsperienza() == null) {
                validationError(env.getProperty("seniorityoesperienza.nonpresenti"), HttpStatus.BAD_REQUEST.value());
            }
        });

        if (jobData.getInizioAttivita() != null && jobData.getFineAttivita() != null
                && jobData.getInizioAttivita().isAfter(jobData.getFineAttivita())) {
            validationError(env.getProperty("iniziofineattivita.noncoerenti"), HttpStatus.BAD_REQUEST.value());
        }
        if (jobData.getScadenza() != null && LocalDate.now().isAfter(jobData.getScadenza())) {
            validationError(env.getProperty("aperturascadenza.noncoerenti"), HttpStatus.BAD_REQUEST.value());
        }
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
    public JobListBO getStatoJob(String stato, Integer page, Integer limit, String ordine, String campoDaOrdinare) {
        log.debug("Recupero la lista dei job aperti o chiusi");

        campoDaOrdinare = campoDaOrdinare == null ? "jobId" : campoDaOrdinare;
        if(ordine == null || StringUtils.indexOfAny(ordine, new String[]{"ASC", "DESC"}) == -1) {
            ordine = "ASC";
        }
        Sort sort = Sort.by(Sort.Direction.valueOf(ordine), campoDaOrdinare);
        List<JobDTO> jobDTOList;
        JobListBO jobListBO = new JobListBO();
        Pageable p = PageRequest.of(page - 1, limit, sort);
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
        return clienteRepository.findAll();
    }


    @Override
    public void modifica(JobData jobData, Integer jobId, String stato) {
        validazioni(jobData);
        Optional<Job> jobOtp = jobRepository.findByJobId(jobId);
        if (jobOtp.isEmpty()) {
            validationError(env.getProperty("job.nonpresente"), HttpStatus.BAD_REQUEST.value());
        } else {
            Job job = jobOtp.get();
            job.setDescrizioneProgetto(jobData.getDescrizioneProgetto() != null ? jobData.getDescrizioneProgetto() : job.getDescrizioneProgetto());
            job.setListaFigureProfessionali(jobData.getListaFigureProfessionali() != null ? jobData.getListaFigureProfessionali() : job.getListaFigureProfessionali());
            job.setPm(jobData.getPm() != null ? jobData.getPm() : job.getPm());
            job.setRisorseRichieste(jobData.getRisorseRichieste() != null ? jobData.getRisorseRichieste() : job.getRisorseRichieste());
            job.setListaFigureProfessionali(jobData.getListaFigureProfessionali() != null ? jobData.getListaFigureProfessionali() : job.getListaFigureProfessionali());
            job.setPriorita(jobData.getPriorita() != null ? jobData.getPriorita() : job.getPriorita());
            job.setInizioAttivita(jobData.getInizioAttivita() != null ? jobData.getInizioAttivita() : job.getInizioAttivita());
            job.setFineAttivita(jobData.getFineAttivita() != null ? jobData.getFineAttivita() : job.getFineAttivita());
            job.setScadenza(jobData.getScadenza() != null ? jobData.getScadenza() : job.getScadenza());
            job.setCliente(jobData.getCliente() != null ? jobData.getCliente() : job.getCliente());
            job.setDataModifica(LocalDate.now());
            job.setStato(stato);
            jobRepository.save(job);
        }

    }

    @Override
    public void cancellaJob(Integer jobId) {
        Optional<Job> jobOpt = jobRepository.findByJobId(jobId);
        if (!jobOpt.isPresent()) {
            validationError(env.getProperty("job.nonpresente"), HttpStatus.BAD_REQUEST.value());
        } else {
            Job jobEliminato = jobOpt.get();
            jobEliminato.setStato("E");
            jobRepository.save(jobEliminato);
        }
    }

    @Override
    public JobDTO getDetatagliJob(Integer jobId) {
        JobDTO jobDTO = null;
        Optional<Job> jobOpt = jobRepository.findByJobId(jobId);

        if (jobOpt.isEmpty()) {
            validationError(env.getProperty("job.nonpresente"), HttpStatus.BAD_REQUEST.value());
        } else {
            jobDTO = jobMapper.toDto(jobOpt.get());
        }
        return jobDTO;
    }


}
