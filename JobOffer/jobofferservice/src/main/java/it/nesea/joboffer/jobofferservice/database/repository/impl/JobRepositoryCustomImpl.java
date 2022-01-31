package it.nesea.joboffer.jobofferservice.database.repository.impl;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import it.nesea.joboffer.jobofferservice.database.repository.JobRepositoryCustom;
import it.nesea.joboffer.jobofferservice.service.dto.JobFilterData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.support.PageableExecutionUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class JobRepositoryCustomImpl implements JobRepositoryCustom {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Override
    public Page<Job> findJobByFilter(String stato, JobFilterData jobFilterData, Pageable pageable) {
        log.debug("{}", jobFilterData.getKnowHow().size());
        Query query = new Query();
        List<Criteria> filtri = new ArrayList<>();

        if(jobFilterData.getPriorita() != null && !jobFilterData.getPriorita().isEmpty()) {
            log.debug("STO VALORIZZANDO CRITERIA CON PRIORITA !!!!!!!!");
            filtri.add(Criteria.where("priorita").is(jobFilterData.getPriorita()));
        }
        if(stato != null && !stato.isEmpty()){
            filtri.add(Criteria.where("stato").is(stato));
        }
        if(jobFilterData.getFigura() != null && !jobFilterData.getFigura().isEmpty()){
            filtri.add(Criteria.where("figura").is(jobFilterData.getFigura()));
        }
        if(jobFilterData.getKnowHow() != null && !jobFilterData.getKnowHow().isEmpty()) {
            filtri.add(Criteria.where("listaFigureProfessionali")
                    .elemMatch(Criteria.where("knowHow").all(jobFilterData.getKnowHow())));
        }
        log.debug("filtri in entata {}", filtri.size());

        Criteria filtriInseriti = new Criteria().andOperator(filtri.toArray(new Criteria[filtri.size()]));
        log.debug("filtri nella query {}", filtriInseriti.toString());
        //aggiunto i filtri alla query
        query.addCriteria(filtriInseriti);
        //paginazione
        query.with(pageable);

        List<Job> jobs = mongoTemplate.find(query, Job.class);
        log.debug("grandezza lista jobs {}", jobs.size());

        return PageableExecutionUtils.getPage(jobs, pageable, () -> mongoTemplate.count(query, Job.class));
    }

}
