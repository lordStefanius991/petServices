package it.nesea.joboffer.jobofferservice.service.mapper;

import it.nesea.joboffer.jobofferservice.database.model.Job;
import it.nesea.joboffer.jobofferservice.service.dto.JobDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface JobMapper {

//    @Mapping(target = "cliente", ignore = true)
//    @Mapping(target = "seniority", ignore = true)
//    @Mapping(target = "modalita", ignore = true)
    /**
     * Mapper da Job a JobDTO
     */
    //JobMapper mapper = Mappers.getMapper(JobMapper.class);

    JobDTO toDto(Job source);

}
