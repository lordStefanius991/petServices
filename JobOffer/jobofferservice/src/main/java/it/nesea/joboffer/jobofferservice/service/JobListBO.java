package it.nesea.joboffer.jobofferservice.service;

import it.nesea.joboffer.jobofferservice.service.dto.JobDTO;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class JobListBO {

    private List<JobDTO> listDTO;
    private Long totalElements;
    private int totalPages;

}
