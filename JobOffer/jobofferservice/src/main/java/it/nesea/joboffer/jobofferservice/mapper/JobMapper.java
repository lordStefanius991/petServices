package it.nesea.joboffer.jobofferservice.mapper;

import it.nesea.joboffer.jobofferservice.dto.FiguraProfessionaleDto;
import it.nesea.joboffer.jobofferservice.dto.JobDto;
import it.nesea.joboffer.jobofferservice.entity.FiguraProfessionale;
import it.nesea.joboffer.jobofferservice.entity.Job;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = {FiguraProfessionaleMapper.class})
public interface JobMapper {

    @Mapping(source = "priorita.nome", target = "priorita")
    @Mapping(source = "stato.nome", target = "stato")
    JobDto toDto(Job job);

    @Mapping(target = "priorita", ignore = true)
    @Mapping(target = "stato", ignore = true)
    Job toEntity(JobDto jobDto);

    List<Job> toEntityList(List<JobDto> jobDtoList);

    List<JobDto> toDtoList(List<Job> jobList);

    @Mapping(target = "priorita", ignore = true)
    @Mapping(target = "stato", ignore = true)
    void updateJobFromDto(JobDto jobDto, @MappingTarget Job job);
}