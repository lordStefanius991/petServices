package it.nesea.nservices.joboffer.mapper;

import it.nesea.nservices.joboffer.dto.CompetenzaDto;
import it.nesea.nservices.joboffer.dto.FiguraProfessionaleDto;
import it.nesea.nservices.joboffer.entity.FiguraProfessionale;
import org.mapstruct.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FiguraProfessionaleMapper {

    // Converte l'entità FiguraProfessionale in DTO, mappando mustHave, niceToHave e il nome della tipologia
    @Mapping(target = "mustHave", source = "mustHave", qualifiedByName = "mapMustHaveToDto")
    @Mapping(target = "niceToHave", source = "niceToHave", qualifiedByName = "mapNiceToHaveToDto")
    @Mapping(target = "idTipologia", source = "tipologia.id")
    @Mapping(target = "tipologia", source = "tipologia.nome")
    FiguraProfessionaleDto toDto(FiguraProfessionale figuraProfessionale);

    // Converte il DTO FiguraProfessionaleDto in entità, ignorando il campo tipologia (non serve nell'entità)
    @Mapping(target = "mustHave", source = "mustHave", qualifiedByName = "mapMustHaveToEntity")
    @Mapping(target = "niceToHave", source = "niceToHave", qualifiedByName = "mapNiceToHaveToEntity")
    @Mapping(target = "tipologia.id", source = "idTipologia") // Mappa idTipologia a tipologia.id
    FiguraProfessionale toEntity(FiguraProfessionaleDto figuraProfessionaleDto);

    // Converte una lista di DTO in lista di entità
    List<FiguraProfessionale> toEntityList(List<FiguraProfessionaleDto> figuraProfessionaleDtoList);

    // Converte una lista di entità in lista di DTO
    List<FiguraProfessionaleDto> toDtoList(List<FiguraProfessionale> figuraProfessionaleList);

    // Aggiorna un'entità esistente con i dati del DTO, mappando mustHave, niceToHave e ignorando tipologia
    @Mapping(target = "mustHave", source = "mustHave", qualifiedByName = "mapMustHaveToEntity")
    @Mapping(target = "niceToHave", source = "niceToHave", qualifiedByName = "mapNiceToHaveToEntity")
    @Mapping(target = "tipologia.id", source = "idTipologia")
    void updateFiguraProfessionaleFromDto(FiguraProfessionaleDto figuraProfessionaleDto, @MappingTarget FiguraProfessionale figuraProfessionale);

    // Converte il Map<String, Integer> di mustHave in un Set<CompetenzaDto> per il DTO
    // Ogni entry del Map diventa un CompetenzaDto, convertendo idCompetenza 0 in null
    @Named("mapMustHaveToDto")
    default Set<CompetenzaDto> mapMustHaveToDto(Map<String, Integer> mustHave) {
        if (mustHave == null) return null;
        return mustHave.entrySet().stream()
                .filter(entry -> entry.getKey() != null)
                .map(entry -> new CompetenzaDto(entry.getValue() == 0 ? null : entry.getValue(), entry.getKey()))
                .collect(Collectors.toSet());
    }

    // Converte il Map<String, Integer> di niceToHave in un Set<CompetenzaDto> per il DTO
    // Converte idCompetenza 0 in null per mantenere il comportamento atteso
    @Named("mapNiceToHaveToDto")
    default Set<CompetenzaDto> mapNiceToHaveToDto(Map<String, Integer> niceToHave) {
        if (niceToHave == null) return null;
        return niceToHave.entrySet().stream()
                .filter(entry -> entry.getKey() != null)
                .map(entry -> new CompetenzaDto(entry.getValue() == 0 ? null : entry.getValue(), entry.getKey()))
                .collect(Collectors.toSet());
    }

    // Converte il Set<CompetenzaDto> di mustHave in un Map<String, Integer> per l'entità
    // Assegna 0 a idCompetenza se null per garantire che tutte le competenze siano salvate
    @Named("mapMustHaveToEntity")
    default Map<String, Integer> mapMustHaveToEntity(Set<CompetenzaDto> mustHave) {
        if (mustHave == null) return null;
        Map<String, Integer> result = new HashMap<>();
        for (CompetenzaDto dto : mustHave) {
            if (dto != null && dto.getCompetenza() != null) {
                result.put(dto.getCompetenza(), dto.getIdCompetenza() != null ? dto.getIdCompetenza() : 0);
            }
        }
        return result;
    }

    // Converte il Set<CompetenzaDto> di niceToHave in un Map<String, Integer> per l'entità
    // Assegna 0 a idCompetenza se null per garantire che tutte le competenze siano salvate
    @Named("mapNiceToHaveToEntity")
    default Map<String, Integer> mapNiceToHaveToEntity(Set<CompetenzaDto> niceToHave) {
        if (niceToHave == null) return null;
        Map<String, Integer> result = new HashMap<>();
        for (CompetenzaDto dto : niceToHave) {
            if (dto != null && dto.getCompetenza() != null) {
                result.put(dto.getCompetenza(), dto.getIdCompetenza() != null ? dto.getIdCompetenza() : 0);
            }
        }
        return result;
    }
}