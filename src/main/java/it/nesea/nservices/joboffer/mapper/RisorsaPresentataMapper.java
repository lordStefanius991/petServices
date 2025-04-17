package it.nesea.nservices.joboffer.mapper;

import it.nesea.nservices.joboffer.dto.RisorsaPresentataDto;
import it.nesea.nservices.joboffer.entity.RisorsaPresentata;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RisorsaPresentataMapper {

    @Mapping(target = "job.id", source = "idJob")
    RisorsaPresentata toEntity(RisorsaPresentataDto dto);

    @Mapping(source = "job.id", target = "idJob")
    RisorsaPresentataDto toDto(RisorsaPresentata entity);

    @Mapping(source = "job.id", target = "idJob")
    List<RisorsaPresentataDto> toDtoList(List<RisorsaPresentata> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "job", ignore = true)
    @Mapping(target = "percentualeCorrispondenza", ignore = true)
    void updateFromDto(RisorsaPresentataDto dto, @MappingTarget RisorsaPresentata entity);
}