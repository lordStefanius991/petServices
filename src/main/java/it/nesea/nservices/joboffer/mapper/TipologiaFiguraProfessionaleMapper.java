
package it.nesea.nservices.joboffer.mapper;

import it.nesea.nservices.joboffer.dto.TipologiaFiguraProfessionaleDto;
import it.nesea.nservices.joboffer.entity.TipologiaFiguraProfessionale;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TipologiaFiguraProfessionaleMapper {
    TipologiaFiguraProfessionaleDto toDto(TipologiaFiguraProfessionale entity);
    List<TipologiaFiguraProfessionaleDto> toDtoList(List<TipologiaFiguraProfessionale> entities);
}
