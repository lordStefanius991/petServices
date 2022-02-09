package it.nesea.joboffer.jobofferservice.service;

public enum Priorita {

    A("ALTA"), B("MEDIA"), C("BASSA");

    public final String descrizione;

    Priorita(String descrizione) {
        this.descrizione = descrizione;
    }

    public String getDescrizione() {
        return this.descrizione;
    }

}
