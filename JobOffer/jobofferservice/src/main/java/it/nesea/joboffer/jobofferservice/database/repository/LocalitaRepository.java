package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.Localita;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LocalitaRepository extends MongoRepository<Localita, String> {
}
