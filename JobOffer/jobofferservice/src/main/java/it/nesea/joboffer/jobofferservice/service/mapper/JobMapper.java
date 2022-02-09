package it.nesea.joboffer.jobofferservice.service.mapper;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import it.nesea.joboffer.jobofferservice.service.dto.JobDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobMapper {

    /**
     * Mapper da Job a JobDTO
     */
    //JobMapper mapper = Mappers.getMapper(JobMapper.class);

    @Mapping(target = "priorita", source = "priorita.descrizione")
    JobDTO toDto(Job source);

}
