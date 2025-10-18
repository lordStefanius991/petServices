package it.nesea.nservices.pet.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pet", schema = "nservices")
@Getter @Setter @ToString
public class Pet {

    public enum Species { DOG, CAT, RABBIT }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 120)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "species", nullable = false, length = 20)
    private Species species;

    @Column(name = "age")
    private Integer age; // >= 0 (validato a livello DTO)

    @Column(name = "owner_name", length = 120)
    private String ownerName;

    @Column(name = "created_at", nullable = false)
    private java.time.LocalDateTime createdAt = java.time.LocalDateTime.now();
}
