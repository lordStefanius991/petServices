package it.nesea.joboffer.jobofferservice.service.mapper;

import it.nesea.joboffer.jobofferservice.database.model.Competenze;
import it.nesea.joboffer.jobofferservice.database.model.FigureProf;
import it.nesea.joboffer.jobofferservice.service.dto.Tipologica;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ListTipoMapper {

    @Mapping(target = "descrizione", source = "competenza")
    Tipologica toDto(Competenze source);

    @Mapping(target = "descrizione", source = "figura")
    Tipologica toDto(FigureProf source);
}
