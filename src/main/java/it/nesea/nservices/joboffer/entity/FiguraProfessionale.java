package it.nesea.nservices.joboffer.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "figura_professionale", schema = "job_offer")
@Getter
@Setter
@ToString
public class FiguraProfessionale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Short id;

    @Column(name = "anni_esperienza")
    private Short anniEsperienza;

    @Column(name = "seniority", length = 50)
    private String seniority;

    @Column(name = "localita_lavoro", length = 255)
    private String localitaLavoro;

    @Column(name = "modalita_lavoro", length = 50)
    private String modalitaLavoro;

    @Column(name = "tariffa_richiesta")
    private BigDecimal tariffaRichiesta;

    @ElementCollection
    @CollectionTable(
            name = "figura_professionale_must_have",
            schema = "job_offer",
            joinColumns = @JoinColumn(name = "id_figura_professionale")
    )
    @Column(name = "competenza")
    private Set<String> mustHave = new HashSet<>();

    @ElementCollection
    @CollectionTable(
            name = "figura_professionale_nice_to_have",
            schema = "job_offer",
            joinColumns = @JoinColumn(name = "id_figura_professionale")
    )
    @Column(name = "competenza")
    private Set<String> niceToHave = new HashSet<>();

    @ManyToMany(mappedBy = "figureProfessionali", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    private Set<Job> jobs = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipologia_figura_professionale")
    private TipologiaFiguraProfessionale tipologia;
}