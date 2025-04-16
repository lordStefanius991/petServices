package it.nesea.nservices.joboffer.repository;

import it.nesea.nservices.joboffer.dto.CompetenzaDto;
import it.nesea.nservices.joboffer.entity.FiguraProfessionale;
import it.nesea.nservices.joboffer.entity.Job;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.MapJoin;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class JobSpecifications {

    public static Specification<Job> hasPriorita(Short prioritaId) {
        return (root, query, criteriaBuilder) ->
                prioritaId == null ? null :
                        criteriaBuilder.equal(root.get("priorita").get("id"), prioritaId);
    }

    public static Specification<Job> hasTipologiaFiguraProfessionale(Short idTipologia) {
        return (root, query, criteriaBuilder) -> {
            if (idTipologia == null) return null;
            Join<Job, FiguraProfessionale> fpJoin = root.join("figureProfessionali");
            return criteriaBuilder.equal(fpJoin.get("tipologia").get("id"), idTipologia);
        };
    }

    public static Specification<Job> hasCompetenze(List<CompetenzaDto> competenze) {
        return (root, query, criteriaBuilder) -> {
            // Forza il caricamento di tutte le figure professionali e delle loro competenze
            root.fetch("figureProfessionali").fetch("mustHave", jakarta.persistence.criteria.JoinType.INNER);
            root.fetch("figureProfessionali").fetch("niceToHave", jakarta.persistence.criteria.JoinType.INNER);

            if (competenze == null || competenze.isEmpty()) {
                return null; // Nessun filtro, restituisci tutte le Job
            }

            Join<Job, FiguraProfessionale> fpJoin = root.join("figureProfessionali");
            MapJoin<FiguraProfessionale, String, Integer> mustHaveJoin = fpJoin.joinMap("mustHave", jakarta.persistence.criteria.JoinType.INNER);
            MapJoin<FiguraProfessionale, String, Integer> niceToHaveJoin = fpJoin.joinMap("niceToHave", jakarta.persistence.criteria.JoinType.INNER);

            var predicates = competenze.stream()
                    .filter(c -> c.getCompetenza() != null)
                    .map(c -> criteriaBuilder.or(
                            criteriaBuilder.equal(mustHaveJoin.key(), c.getCompetenza()),
                            criteriaBuilder.equal(niceToHaveJoin.key(), c.getCompetenza())
                    ))
                    .toList();

            return criteriaBuilder.or(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };
    }

    public static Specification<Job> searchJobs(Short prioritaId, Short idTipologia, List<CompetenzaDto> competenze) {
        return Specification.where(hasPriorita(prioritaId))
                .and(hasTipologiaFiguraProfessionale(idTipologia))
                .and(hasCompetenze(competenze));
    }
}