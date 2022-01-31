package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.database.model.*;
import it.nesea.joboffer.jobofferservice.database.repository.ClienteRepository;
import it.nesea.joboffer.jobofferservice.database.repository.JobRepository;
import it.nesea.joboffer.jobofferservice.database.repository.JobStatoRepository;
import it.nesea.joboffer.jobofferservice.database.repository.LocalitaRepository;
import it.nesea.joboffer.jobofferservice.service.dto.JobDTO;
import it.nesea.joboffer.jobofferservice.service.dto.JobFilterData;
import it.nesea.joboffer.jobofferservice.service.mapper.JobMapper;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@AllArgsConstructor
public class JobServiceImpl extends ServiceBase implements JobService {

    private HttpServletRequest request;
    private JobRepository jobRepository;
    private JobMapper jobMapper;
    private ClienteRepository clienteRepository;
    private LocalitaRepository localitaRepository;
    private JobStatoRepository jobStatoRepository;

    private static final String JOB_NON_PRESENTE = "job.nonpresente";

    @Override
    public void insertJob(JobData jobData) {

        String user = request.getHeader("__User-Id");
        log.debug("Utente autenticato: {}", user);

        validazioniDate(jobData);
        validazioneTariffe(jobData);
        Job newjob = new Job();

        newjob.setJobId(jobRepository.findAll().size() + 1);
        newjob.setApertura(LocalDate.now());
        newjob.setDataModifica(newjob.getApertura());
        newjob.setScadenza(jobData.getScadenzaLD());
        newjob.setPriorita(jobData.getPriorita());
        newjob.setInizioAttivita(jobData.getInizioAttivitaLD());
        newjob.setFineAttivita(jobData.getFineAttivitaLD());
        Cliente cliente = new Cliente();
        cliente.setId(jobData.getCliente().getId());
        cliente.setNome(jobData.getCliente().getNome().toUpperCase());
        if (clienteRepository.findByNome(cliente.getNome()).isEmpty()) {
            clienteRepository.insert(cliente);
        }
        newjob.setCliente(cliente);
        newjob.setPm(jobData.getPm());
        newjob.setDescrizioneProgetto(jobData.getDescrizioneProgetto());
        newjob.setRisorseRichieste(jobData.getRisorseRichieste());
        newjob.setFigura(jobData.getFigura());
        newjob.setListaFigureProfessionali(jobData.getListaFigureProfessionali());
        newjob.setNote(jobData.getNote());
        newjob.setStato("A");

        jobRepository.insert(newjob);
    }

    private void validazioniDate(JobData jobData) {

        trasformDates(jobData);

        List<FiguraProfessionale> listaFig = new ArrayList<>(jobData.getListaFigureProfessionali());
        listaFig.forEach(f -> {
            if (f.getSeniority() == null && f.getAnniEsperienza() == null) {
                validationError(env.getProperty("seniorityoesperienza.nonpresenti"), HttpStatus.BAD_REQUEST.value());
            }
        });

        if (jobData.getInizioAttivitaLD() != null && jobData.getFineAttivitaLD() != null
                && jobData.getInizioAttivitaLD().isAfter(jobData.getFineAttivitaLD())) {
            validationError(env.getProperty("iniziofineattivita.noncoerenti"), HttpStatus.BAD_REQUEST.value());
        }
        if (jobData.getScadenzaLD() != null && LocalDate.now().isAfter(jobData.getScadenzaLD())) {
            validationError(env.getProperty("aperturascadenza.noncoerenti"), HttpStatus.BAD_REQUEST.value());
        }
    }

    private void trasformDates(JobData jobData) {
        if (jobData.getScadenza() != null && !jobData.getScadenza().isEmpty()) {
            try {
                jobData.setScadenzaLD(LocalDate.parse(jobData.getScadenza()));
            } catch (Exception ex) {
                validationError(env.getProperty("data.scadenza.non.corretta"), HttpStatus.BAD_REQUEST.value());
            }
        }

        if (jobData.getInizioAttivita() != null && !jobData.getInizioAttivita().isEmpty()) {
            try {
                jobData.setInizioAttivitaLD(LocalDate.parse(jobData.getInizioAttivita()));
            } catch (Exception ex) {
                validationError(env.getProperty("data.inizio.attivita.non.corretta"), HttpStatus.BAD_REQUEST.value());
            }
        }

        if (jobData.getFineAttivita() != null && !jobData.getFineAttivita().isEmpty()) {
            try {
                jobData.setFineAttivitaLD(LocalDate.parse(jobData.getFineAttivita()));
            } catch (Exception ex) {
                validationError(env.getProperty("data.fine.attivita.non.corretta"), HttpStatus.BAD_REQUEST.value());
            }
        }

    }

    private String validazioneTariffe(JobData jobData) {
        if (!jobData.getListaFigureProfessionali().isEmpty()) {
            List<FiguraProfessionale> figureProfessionali = new ArrayList<>(jobData.getListaFigureProfessionali());
            for (FiguraProfessionale f : figureProfessionali) {

                if (f.getTariffaMin() != null && f.getTariffaMax() != null && f.getTariffaMin() > f.getTariffaMax()) {
                    validationError(env.getProperty("tariffe.noncoerenti"), HttpStatus.BAD_REQUEST.value());
                }
                String confrontoCostoTariffa = confontoCostoTariffe(f);
                if (confrontoCostoTariffa != null) return confrontoCostoTariffa;
            }
        }
        return "NOWARNING";
    }

    private String confontoCostoTariffe(FiguraProfessionale f) {
        if (!f.getRisorsaPresentata().isEmpty()) {
            List<RisorsaPresentata> risorsePresentate = new ArrayList<>(f.getRisorsaPresentata());
            for (RisorsaPresentata r : risorsePresentate) {
                if (f.getTariffaMin() != null && r.getCosto() < f.getTariffaMin()) {
                    return "COSTOBASSO";
                }
                if (f.getTariffaMax() != null && r.getCosto() > f.getTariffaMax()) {
                    return "COSTOELEVATO";
                }
            }
        }
        return null;
    }

    @Override
    public JobListBO getStatoJob(String stato, Integer page, Integer limit, String ordine, String campoDaOrdinare, JobFilterData jobFilterData) {
        log.debug("Recupero la lista dei job aperti o chiusi");

        List<Sort.Order> orders = getOrders(ordine, campoDaOrdinare);
        Sort sort = Sort.by(orders);
        List<JobDTO> jobDTOList;
        JobListBO jobListBO = new JobListBO();
        Pageable p = PageRequest.of(page - 1, limit, sort);
       // Page<Job> jobPage = jobRepository.findByStato(stato, p);
        log.debug("CHIAMO IL REPOSITORY CUSTOM ");
        Page<Job> jobPage = jobRepository.findJobByFilter(stato, jobFilterData, p);
        log.debug("GRANDEZZA PAGE TROVATA CUSTOM {}", jobPage.getSize());
        jobPage.forEach(j -> { log.debug("dentro la page di ritorno {}", j.getJobId());});
        jobDTOList = jobPage.get().map(j -> jobMapper.toDto(j))
                .collect(Collectors.toList());
        contRisPresentateRisValidate(jobDTOList);
        jobListBO.setListDTO(jobDTOList);

        jobListBO.setTotalElements(jobPage.getTotalElements());
        jobListBO.setTotalPages(jobPage.getTotalPages());


        return jobListBO;
    }

    private List<Sort.Order> getOrders(String ordine, String campoDaOrdinare) {
        List<Sort.Order> orders = new ArrayList<>();
        if (campoDaOrdinare == null) {
            orders.add(Sort.Order.desc("dataModifica"));
        } else {
            if ("DESC".equals(ordine)) {
                orders.add(Sort.Order.desc(campoDaOrdinare));

            } else {
                orders.add(Sort.Order.asc(campoDaOrdinare));
            }
        }
        if (!"jobId".equals(campoDaOrdinare)) {
            orders.add(Sort.Order.asc("jobId"));
        }

        return orders;
    }

    @Override
    public List<Cliente> getAllClienti() {
        String user = request.getHeader("user");
        log.debug("Utente autenticato: {}", user);
        return clienteRepository.findAll();
    }


    @Override
    public String modifica(JobData jobData, Integer jobId, String stato) {
        validazioniDate(jobData);
        String warning = validazioneTariffe(jobData);
        Optional<Job> jobOtp = jobRepository.findByJobId(jobId);
        if (jobOtp.isEmpty()) {
            validationError(env.getProperty(JOB_NON_PRESENTE), HttpStatus.BAD_REQUEST.value());
        } else {
            Job job = jobOtp.get();
            job.setDescrizioneProgetto(jobData.getDescrizioneProgetto());
            job.setListaFigureProfessionali(jobData.getListaFigureProfessionali() != null ? jobData.getListaFigureProfessionali() : job.getListaFigureProfessionali());
            job.setPm(jobData.getPm() != null ? jobData.getPm() : job.getPm());
            job.setRisorseRichieste(jobData.getRisorseRichieste() != null ? jobData.getRisorseRichieste() : job.getRisorseRichieste());
            job.setPriorita(jobData.getPriorita() != null ? jobData.getPriorita() : job.getPriorita());
            setDate(jobData, job);
            if (clienteRepository.findByNome(jobData.getCliente().getNome()).isEmpty()) {
                clienteRepository.insert(jobData.getCliente());
            }
            job.setCliente(jobData.getCliente() != null ? jobData.getCliente() : job.getCliente());
            job.setNote(jobData.getNote());
            job.setStato(stato);
            jobRepository.save(job);
        }
        return warning;
    }

    private void setDate(JobData jobData, Job job) {
        job.setScadenza(jobData.getScadenzaLD() != null ? jobData.getScadenzaLD() : job.getScadenza());
        job.setInizioAttivita(jobData.getInizioAttivitaLD() != null ? jobData.getInizioAttivitaLD() : job.getInizioAttivita());
        job.setFineAttivita(jobData.getFineAttivitaLD() != null ? jobData.getFineAttivitaLD() : job.getFineAttivita());
        job.setDataModifica(LocalDate.now());
    }

    @Override
    public void cancellaJob(Integer jobId) {
        Optional<Job> jobOpt = jobRepository.findByJobId(jobId);
        if (jobOpt.isEmpty()) {
            validationError(env.getProperty(JOB_NON_PRESENTE), HttpStatus.BAD_REQUEST.value());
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
            validationError(env.getProperty(JOB_NON_PRESENTE), HttpStatus.BAD_REQUEST.value());
        } else {
            jobDTO = jobMapper.toDto(jobOpt.get());
        }
        return jobDTO;
    }

    @Override
    public List<String> getAllLocalita() {
        List<Localita> lista = localitaRepository.findAll();
        List<String> listaNomiLocalita = new ArrayList<>();
        lista.forEach(l -> listaNomiLocalita.add(l.getNome().trim()));
        return listaNomiLocalita;
    }

    @Override
    public List<String> getAllStati() {
        List<JobStato> lista = jobStatoRepository.findAll();
        List<String> listaCodiciStato = new ArrayList<>();
        lista.forEach(ls -> listaCodiciStato.add(ls.getId()));
        return listaCodiciStato;
    }

    public void contRisPresentateRisValidate(List<JobDTO> jobDTOList) {
        log.debug("QUI CONTEGGIO LE RISORSE PRESENTATE E VALIDATE");

        for (JobDTO j : jobDTOList) {
            int totRisorsePresentate = 0;
            int totRisorseValidate = 0;
            List<FiguraProfessionale> figureProfessionali = new ArrayList<>(j.getListaFigureProfessionali());
            for (FiguraProfessionale f : figureProfessionali) {
                totRisorsePresentate += f.getRisorsaPresentata().size();
                totRisorseValidate += (int) f.getRisorsaPresentata().stream().filter(
                        risorsaPresentata -> "SI".equals(risorsaPresentata.getValidata())).count();
            }
            j.setTotRisorsePresentate(totRisorsePresentate);
            j.setTotRisorseValidate(totRisorseValidate);
        }
    }

}
