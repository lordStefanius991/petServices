package it.nesea.nservices.joboffer.mapper;

import it.nesea.nservices.joboffer.dto.FiguraProfessionaleDto;
import it.nesea.nservices.joboffer.entity.FiguraProfessionale;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface FiguraProfessionaleMapper {

    FiguraProfessionaleDto toDto(FiguraProfessionale figuraProfessionale);

    FiguraProfessionale toEntity(FiguraProfessionaleDto figuraProfessionaleDto);

    List<FiguraProfessionale> toEntityList(List<FiguraProfessionaleDto> figuraProfessionaleDtoList);

    List<FiguraProfessionaleDto> toDtoList(List<FiguraProfessionale> figuraProfessionaleList);

    void updateFiguraProfessionaleFromDto(FiguraProfessionaleDto figuraProfessionaleDto, @MappingTarget FiguraProfessionale figuraProfessionale);
}