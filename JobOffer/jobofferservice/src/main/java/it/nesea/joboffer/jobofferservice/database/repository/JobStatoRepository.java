package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.JobStato;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JobStatoRepository extends MongoRepository<JobStato, String> {

}
