package it.nesea.nservices.joboffer.mapper;

import it.nesea.nservices.joboffer.dto.FiguraProfessionaleDto;
import it.nesea.nservices.joboffer.entity.FiguraProfessionale;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FiguraProfessionaleMapper {

    FiguraProfessionaleDto toFiguraProfessionaleDto(FiguraProfessionale figuraProfessionale);

    FiguraProfessionale toFiguraProfessionaleEntity(FiguraProfessionaleDto figuraProfessionaleDto);

    List<FiguraProfessionale> toFiguraProfessionaleEntityList(List<FiguraProfessionaleDto> figuraProfessionaleDtoList);

    List<FiguraProfessionaleDto> toFiguraProfessionaleDtoList(List<FiguraProfessionale> figuraProfessionaleList);
}