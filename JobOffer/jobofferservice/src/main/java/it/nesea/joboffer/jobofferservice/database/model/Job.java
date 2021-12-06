package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;
import java.util.Set;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "job")
public class Job {

    @Id
    private String id;
    @Indexed(unique = true)
    private String jobId;
    @Field("apertura")
    private LocalDate apertura;
    @Field("scadenza")
    private LocalDate scadenza;
    @Field("priorita")
    private String priorita;
    @Field("inizioAtt")
    private LocalDate inizioAttivita;
    @Field("fineAtt")
    private LocalDate fineAttivita;
    @DBRef
    private Cliente cliente;
    @Field("pm")
    private String pm;
    @Field("descrizione")
    private String descrizioneProgetto;
    @Field("risorse")
    private Integer risorseRichieste;
    @Field("esperienza")
    private Integer anniEsperienza;
    private Seniority seniority;
    private Set<FiguraProfessionale> listaFigureProfessionali;

    private String note;
    private String stato;

    private LocalDate dataModifica;

}
