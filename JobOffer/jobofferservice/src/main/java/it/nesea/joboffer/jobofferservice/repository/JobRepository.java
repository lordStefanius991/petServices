package it.nesea.joboffer.jobofferservice.repository;

import it.nesea.joboffer.jobofferservice.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer> {

    List<Job> findByIdCliente(Short idCliente);
}