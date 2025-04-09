package it.nesea.nservices.joboffer.repository;

import it.nesea.nservices.joboffer.entity.TipologiaFiguraProfessionale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipologiaFiguraProfessionaleRepository extends JpaRepository<TipologiaFiguraProfessionale, Short> {
}