package it.nesea.joboffer.jobofferservice.database.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "localita")
public class Localita {

    @Id
    private String id;
    private String nome;
    private String sigla;
    private String regione;

}
