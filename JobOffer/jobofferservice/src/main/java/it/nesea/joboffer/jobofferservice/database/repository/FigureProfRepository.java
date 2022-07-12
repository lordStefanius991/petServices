package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.FigureProf;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FigureProfRepository extends MongoRepository<FigureProf, String> {

}
