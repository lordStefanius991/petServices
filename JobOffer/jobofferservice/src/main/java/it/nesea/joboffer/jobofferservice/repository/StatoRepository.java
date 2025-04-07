package it.nesea.joboffer.jobofferservice.repository;


import it.nesea.joboffer.jobofferservice.entity.Stato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StatoRepository extends JpaRepository<Stato, Short> {

    Optional<Stato> findByNome(String nome);
}