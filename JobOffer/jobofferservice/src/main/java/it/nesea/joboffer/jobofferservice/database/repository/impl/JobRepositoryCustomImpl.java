package it.nesea.joboffer.jobofferservice.database.repository.impl;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import it.nesea.joboffer.jobofferservice.database.repository.JobRepositoryCustom;
import it.nesea.joboffer.jobofferservice.service.JobUtils;
import it.nesea.joboffer.jobofferservice.service.dto.JobFilterData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.support.PageableExecutionUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class JobRepositoryCustomImpl implements JobRepositoryCustom {

    @Autowired
    private MongoOperations mongoOperations;

    @Override
    public Page<Job> findJobByFilter(String stato, JobFilterData jobFilterData, Pageable pageable) {
        Query query = new Query();
        List<Criteria> filtri = new ArrayList<>();

        if (stato != null && !stato.isEmpty()) {
            filtri.add(Criteria.where("stato").is(stato));
        }
        if (jobFilterData != null) {
            if (jobFilterData.getPriorita() != null && !jobFilterData.getPriorita().isEmpty()) {
                filtri.add(Criteria.where("priorita").is(JobUtils.transformerPriorita(jobFilterData.getPriorita())));
            }
            if (jobFilterData.getFigura() != null && !jobFilterData.getFigura().isEmpty()) {
                filtri.add(Criteria.where("figura").is(jobFilterData.getFigura()));
            }
            if (jobFilterData.getKnowHow() != null && !jobFilterData.getKnowHow().isEmpty()) {
                filtri.add(Criteria.where("listaFigureProfessionali.knowHow").
                        in(jobFilterData.getKnowHow()));
            }
        }

        Criteria filtriInseriti = new Criteria().andOperator(filtri.toArray(new Criteria[filtri.size()]));

        // Aggiungo i filtri alla query
        query.addCriteria(filtriInseriti);
        //Aggiungo paginazione
        query.with(pageable);

        List<Job> jobs = mongoOperations.find(query, Job.class);
        log.debug("NUMERO DEI JOB NELLA LISTA TEMP JOBS : {}", jobs);

        return PageableExecutionUtils.getPage(jobs, pageable, () -> mongoOperations.
                count(query.limit(-1).skip(-1), Job.class));
    }

}
