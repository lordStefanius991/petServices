package it.nesea.joboffer.jobofferservice.database.repository;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface JobRepository extends MongoRepository<Job, String> {

//    @Query(value="{ 'jobStato.$id' : ?0 }")
    Page<Job> findByStato(String id, Pageable pageable);

    Optional<Job> findByJobId(Integer jobId);

    void deleteByJobId(Integer jobId);
}
