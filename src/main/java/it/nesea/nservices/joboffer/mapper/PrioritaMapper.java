package it.nesea.nservices.joboffer.mapper;

import it.nesea.nservices.joboffer.dto.PrioritaDto;
import it.nesea.nservices.joboffer.entity.Priorita;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PrioritaMapper {
    PrioritaDto toDto(Priorita entity);
    List<PrioritaDto> toDtoList(List<Priorita> entities);
}