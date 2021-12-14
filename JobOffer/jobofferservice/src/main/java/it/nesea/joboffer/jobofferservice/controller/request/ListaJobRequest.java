package it.nesea.joboffer.jobofferservice.controller.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.domain.Sort;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@ToString(callSuper = true)
public class ListaJobRequest extends BaseRequest{

    @NotNull(message = "page.notnull")
    @Min(value = 1, message = "page.nummin")
    private Integer page;

    @NotNull(message = "limit.notnull")
    @Min(value = 1, message = "limit.nummin")
    private Integer limit;

    private Sort sort;
}
