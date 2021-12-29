package it.nesea.joboffer.jobofferservice.database.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "jobstato")
public class JobStato {

    @Id
    @NotNull(message = "idstato.notnull")
    private String id;
    private String descrizione;

    }

