package it.nesea.joboffer.jobofferservice.database.model;

import lombok.ToString;

@ToString
public enum Modalita {
    SEDE("in sede"),
    REMOTO("da remoto");

    private String value;

    Modalita(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}


