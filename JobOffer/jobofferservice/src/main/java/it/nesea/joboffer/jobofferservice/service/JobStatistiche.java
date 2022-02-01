package it.nesea.joboffer.jobofferservice.service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;

public class JobStatistiche {

    private void prova() {

        LocalDate now = LocalDate.of(2021,7,5);
        LocalDate primoDelMese = LocalDate.of(now.getYear(),now.getMonth(),1);
        LocalDate ultimoDelMese = primoDelMese.plusMonths(1).minusDays(1);
        Date primoBuonoPerMongo = Date.from(Instant.from(primoDelMese));
        Date ultimoBuonoPerMongo = Date.from(Instant.from(ultimoDelMese));
    }
}
