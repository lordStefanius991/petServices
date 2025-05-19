package it.nesea.nservices.joboffer.repository;

import it.nesea.nservices.joboffer.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer>, JpaSpecificationExecutor<Job> {

    List<Job> findByIdCliente(Short idCliente);


    List<Job> findByPrioritaId(Short prioritaId);

    @Query(value = "SELECT COUNT(*) > 0 FROM job_offer.job_figura_professionale WHERE id_job = :jobId AND id_figura_professionale = :figuraId", nativeQuery = true)
    boolean existsJobFiguraProfessionale(@Param("jobId") Integer jobId, @Param("figuraId") Short figuraId);

    @Modifying
    @Query(value = "INSERT INTO job_offer.job_figura_professionale (id_job, id_figura_professionale) VALUES (:jobId, :figuraId)", nativeQuery = true)
    void insertJobFiguraProfessionale(@Param("jobId") Integer jobId, @Param("figuraId") Short figuraId);

}
