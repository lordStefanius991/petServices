package it.nesea.joboffer.jobofferservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "priorita", schema = "job_offer")
@Getter
@Setter
@ToString
public class Priorita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Short id;

    @Column(name = "code", nullable = false, unique = true, length = 15)
    private String code;

    @Column(name = "nome", nullable = false, unique = true, length = 50)
    private String nome;
}