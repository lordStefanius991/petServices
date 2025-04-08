package it.nesea.nservices.joboffer.repository;

import it.nesea.nservices.joboffer.entity.FiguraProfessionale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FiguraProfessionaleRepository extends JpaRepository<FiguraProfessionale, Short> {
}