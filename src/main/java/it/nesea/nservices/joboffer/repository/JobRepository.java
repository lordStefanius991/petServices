package it.nesea.nservices.joboffer.repository;

import it.nesea.nservices.joboffer.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer> {

    List<Job> findByIdCliente(Short idCliente);


    List<Job> findByPrioritaId(Short prioritaId);

    @Query("SELECT DISTINCT j FROM Job j JOIN j.figureProfessionali fp WHERE fp.tipologia.id = :idTipologia")
    List<Job> findByTipologiaFiguraProfessionaleId(Short idTipologia);
}
