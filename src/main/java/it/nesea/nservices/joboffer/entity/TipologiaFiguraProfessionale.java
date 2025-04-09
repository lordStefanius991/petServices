package it.nesea.nservices.joboffer.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "tipologia_figura_professionale", schema = "job_offer")
@Getter
@Setter
@ToString
public class TipologiaFiguraProfessionale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Short id;

    @Column(name = "code", nullable = false, unique = true, length = 15)
    private String code;

    @Column(name = "nome", nullable = false, unique = true, length = 50)
    private String nome;
}