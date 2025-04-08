package it.nesea.nservices.joboffer.mapper;

import it.nesea.nservices.joboffer.dto.JobDto;
import it.nesea.nservices.joboffer.entity.Job;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", uses = {FiguraProfessionaleMapper.class}, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface JobMapper {

    @Mapping(source = "priorita.nome", target = "priorita")
    @Mapping(source = "stato.nome", target = "stato")
    @Mapping(target = "cliente", ignore = true)
    JobDto toDto(Job job);

    @Mapping(target = "priorita", ignore = true)
    @Mapping(target = "stato", ignore = true)
    Job toEntity(JobDto jobDto);

    List<Job> toEntityList(List<JobDto> jobDtoList);

    List<JobDto> toDtoList(List<Job> jobList);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "priorita", ignore = true)
    @Mapping(target = "stato", ignore = true)
    void updateJobFromDto(JobDto jobDto, @MappingTarget Job job);
}