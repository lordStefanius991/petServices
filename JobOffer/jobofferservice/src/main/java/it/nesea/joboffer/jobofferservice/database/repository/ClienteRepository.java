package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClienteRepository extends MongoRepository<Cliente, String> {
}
