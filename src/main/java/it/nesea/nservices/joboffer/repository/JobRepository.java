package it.nesea.nservices.joboffer.repository;

import it.nesea.nservices.joboffer.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer>, JpaSpecificationExecutor<Job> {

    List<Job> findByIdCliente(Short idCliente);


    List<Job> findByPrioritaId(Short prioritaId);

}
