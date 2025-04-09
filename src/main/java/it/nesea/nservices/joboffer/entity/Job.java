package it.nesea.nservices.joboffer.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "job", schema = "job_offer")
@Getter
@Setter
@ToString
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "data_apertura", nullable = false)
    private LocalDate dataApertura = LocalDate.now();

    @Column(name = "data_scadenza")
    private LocalDate dataScadenza;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_priorita", nullable = false)
    private Priorita priorita;

    @Column(name = "data_inizio_attivita")
    private LocalDate dataInizioAttivita;

    @Column(name = "data_fine_attivita")
    private LocalDate dataFineAttivita;

    @Column(name = "id_cliente", nullable = false)
    private Short idCliente;

    @Column(name = "pm", nullable = false, length = 255)
    private String pm;

    @Column(name = "descrizione_progetto", length = 3000)
    private String descrizioneProgetto;

    @Column(name = "numero_risorse_richieste", nullable = false)
    private Short numeroRisorseRichieste;

    @Column(name = "note", length = 1000)
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_stato", nullable = false)
    private Stato stato;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "job_figura_professionale",
            schema = "job_offer",
            joinColumns = @JoinColumn(name = "id_job"),
            inverseJoinColumns = @JoinColumn(name = "id_figura_professionale")
    )
    private Set<FiguraProfessionale> figureProfessionali = new HashSet<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "job_risorsa_presentata",
            schema = "job_offer",
            joinColumns = @JoinColumn(name = "id_job"),
            inverseJoinColumns = @JoinColumn(name = "id_risorsa_presentata")
    )
    private Set<RisorsaPresentata> risorsePresentate = new HashSet<>();

    @PrePersist
    protected void onCreate() {
        if (dataApertura == null) {
            dataApertura = LocalDate.now();
        }
    }
}