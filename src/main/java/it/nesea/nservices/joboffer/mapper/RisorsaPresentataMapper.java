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
    @Mapping(target = "idFiguraProfessionale", source = "idFiguraProfessionale")
    RisorsaPresentata toEntity(RisorsaPresentataDto dto);

    @Mapping(source = "job.id", target = "idJob")
    @Mapping(source = "idFiguraProfessionale", target = "idFiguraProfessionale")
    RisorsaPresentataDto toDto(RisorsaPresentata entity);

    @Mapping(source = "job.id", target = "idJob")
    @Mapping(source = "idFiguraProfessionale", target = "idFiguraProfessionale")
    List<RisorsaPresentataDto> toDtoList(List<RisorsaPresentata> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "job", ignore = true)
    @Mapping(target = "idFiguraProfessionale", source = "idFiguraProfessionale")
    void updateFromDto(RisorsaPresentataDto dto, @MappingTarget RisorsaPresentata entity);}