package it.nesea.joboffer.jobofferservice.repository;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JobRepository extends MongoRepository<Job, String> {

}
