package it.nesea.nservices.joboffer.repository;


import it.nesea.nservices.joboffer.entity.Stato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StatoRepository extends JpaRepository<Stato, Short> {

    Optional<Stato> findByNome(String nome);
}