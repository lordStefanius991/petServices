package it.nesea.nservices.joboffer.repository;

import it.nesea.nservices.joboffer.entity.RisorsaPresentata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RisorsaPresentataRepository extends JpaRepository<RisorsaPresentata, Integer> {
}