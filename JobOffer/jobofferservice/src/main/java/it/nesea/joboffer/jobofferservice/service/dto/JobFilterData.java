package it.nesea.joboffer.jobofferservice.service.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;

@Getter
@Setter
@ToString
public class JobFilterData {

    private String figura;
    private String priorita;
    private ArrayList<String> knowHow;
}
