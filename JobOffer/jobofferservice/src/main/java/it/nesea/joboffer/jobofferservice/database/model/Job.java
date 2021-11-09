package it.nesea.joboffer.jobofferservice.database.model;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "job")
public class Job {

   // @Id
   // private String id;
   // @Indexed(unique = true)
   // private String jobId;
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
    @Field("seniority")
    private Seniority seniority;
    @Field("figura")
    private String figuraProfessionale;
    @Field("knowHow")
    private String knowHow;
    @Field("mustHave")
    private String mustHave;
    @Field("betterToHave")
    private String betterToHave;
    @Field("lingue")
    private String lingue;
    @Field("localita")
    private String localita;
    @Field("modalita")
    private Modalita modalita;
    @Field("tariffa")
    private Integer tariffaRichiesta;
    @Field("note")
    private String note;
    @Field("stato")
    private String stato;

}
