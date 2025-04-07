package it.nesea.joboffer.jobofferservice.repository;


import it.nesea.joboffer.jobofferservice.entity.Priorita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PrioritaRepository extends JpaRepository<Priorita, Short> {

    Optional<Priorita> findByNome(String nome);
}