package it.nesea.joboffer.jobofferservice.database.model;

import it.nesea.joboffer.jobofferservice.service.Priorita;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ToString
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "job")
public class Job {

    @Version
    private Long version;
    @Id
    private String id;
    @Indexed(unique = true)
    private Integer jobId;
    @Field("apertura")
    private LocalDate apertura;
    @Field("scadenza")
    private LocalDate scadenza;
    @Field("priorita")
    private Priorita priorita;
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

    private String figura;

    private List<FiguraProfessionale> listaFigureProfessionali;

    private String note;
    private String stato;

    private LocalDateTime dataModifica;

}
