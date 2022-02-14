package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface JobRepository extends MongoRepository<Job, String>, JobRepositoryCustom{

    Optional<Job> findByJobIdAndStatoNot(Integer jobId, String stato);

}
