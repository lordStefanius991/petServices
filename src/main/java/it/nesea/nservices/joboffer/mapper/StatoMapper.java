package it.nesea.nservices.joboffer.mapper;

import it.nesea.nservices.joboffer.dto.StatoDto;
import it.nesea.nservices.joboffer.entity.Stato;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StatoMapper {
    StatoDto toDto(Stato entity);
    List<StatoDto> toDtoList(List<Stato> entities);
}