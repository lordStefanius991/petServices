package it.nesea.nservices.joboffer.repository;

import it.nesea.nservices.joboffer.dto.CompetenzaDto;
import it.nesea.nservices.joboffer.entity.FiguraProfessionale;
import it.nesea.nservices.joboffer.entity.Job;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class JobSpecifications {

    // Filtro per priorità
    public static Specification<Job> hasPriorita(Short prioritaId) {
        return (root, query, criteriaBuilder) ->
                prioritaId == null ? null :
                        criteriaBuilder.equal(root.get("priorita").get("id"), prioritaId);
    }

    // Filtro per tipologia figura professionale
    public static Specification<Job> hasTipologiaFiguraProfessionale(Short idTipologia) {
        return (root, query, criteriaBuilder) -> {
            if (idTipologia == null) return null;
            Join<Job, FiguraProfessionale> fpJoin = root.join("figureProfessionali");
            return criteriaBuilder.equal(fpJoin.get("tipologia").get("id"), idTipologia);
        };
    }

    // Filtro per competenze (mustHave o niceToHave)
    public static Specification<Job> hasCompetenze(List<CompetenzaDto> competenze) {
        return (root, query, criteriaBuilder) -> {
            if (competenze == null || competenze.isEmpty()) return null;

            Join<Job, FiguraProfessionale> fpJoin = root.join("figureProfessionali");
            Join<FiguraProfessionale, String> mustHaveJoin = fpJoin.join("mustHave");
            Join<FiguraProfessionale, String> niceToHaveJoin = fpJoin.join("niceToHave");

            // Creo una lista di predicati per ogni competenza
            var predicates = competenze.stream()
                    .filter(c -> c.getCompetenza() != null)
                    .map(c -> criteriaBuilder.or(
                            criteriaBuilder.equal(mustHaveJoin, c.getCompetenza()),
                            criteriaBuilder.equal(niceToHaveJoin, c.getCompetenza())
                    ))
                    .toList();

            // Combino i predicati con OR (almeno una competenza deve corrispondere)
            return criteriaBuilder.or(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };
    }

    // Combina tutti i filtri
    public static Specification<Job> searchJobs(Short prioritaId, Short idTipologia, List<CompetenzaDto> competenze) {
        return Specification.where(hasPriorita(prioritaId))
                .and(hasTipologiaFiguraProfessionale(idTipologia))
                .and(hasCompetenze(competenze));
    }
}