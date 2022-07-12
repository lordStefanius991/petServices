package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.Competenze;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CompetenzeRepository extends MongoRepository<Competenze, String> {

}
