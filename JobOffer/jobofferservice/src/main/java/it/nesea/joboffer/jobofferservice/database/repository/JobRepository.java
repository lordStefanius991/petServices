package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JobRepository extends MongoRepository<Job, String> {

    Page<Job> findByStato(String stato, Pageable pageable);

}
