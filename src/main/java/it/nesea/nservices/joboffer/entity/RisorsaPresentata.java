package it.nesea.nservices.joboffer.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "risorsa_presentata", schema = "job_offer")
@Getter
@Setter
@ToString
public class RisorsaPresentata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_job", nullable = false)
    private Job job;

    @Column(name = "id_utente", nullable = false)
    private Integer idUtente;

    @Column(name = "id_figura_professionale", nullable = false)
    private Short idFiguraProfessionale;

    @Column(name = "costo", nullable = false)
    private BigDecimal costo;

    @Column(name = "percentuale_corrispondenza", nullable = false)
    private BigDecimal percentualeCorrispondenza;

    @Column(name = "feedback", length = 500)
    private String feedback;



    @PrePersist
    @PreUpdate
    protected void validate() {
        if (percentualeCorrispondenza != null &&
                (percentualeCorrispondenza.compareTo(BigDecimal.ZERO) < 0 ||
                        percentualeCorrispondenza.compareTo(BigDecimal.valueOf(100)) > 0)) {
            throw new IllegalArgumentException("PercentualeCorrispondenza must be between 0 and 100");
        }
    }
}