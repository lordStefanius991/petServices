package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import it.nesea.joboffer.jobofferservice.service.dto.JobFilterData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobRepositoryCustom {

    Page<Job> findJobByFilter(String id, JobFilterData jobFilterData, Pageable pageable);
}
