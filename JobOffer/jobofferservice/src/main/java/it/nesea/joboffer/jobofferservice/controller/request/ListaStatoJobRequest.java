package it.nesea.joboffer.jobofferservice.controller.request;

import it.nesea.joboffer.jobofferservice.service.dto.JobFilterData;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@ToString(callSuper = true)
public class ListaStatoJobRequest {

    @NotNull(message = "page.notnull")
    @Min(value = 1, message = "page.nummin")
    private Integer page;

    @NotNull(message = "limit.notnull")
    @Min(value = 1, message = "limit.nummin")
    private Integer limit;

    private String ordine;
    private String campoDaOrdinare;

    private String stato;
    private JobFilterData jobFilterData;
}
