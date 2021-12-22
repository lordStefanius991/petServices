package it.nesea.joboffer.jobofferservice.database.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "cliente")
public class Cliente {

    @Id
    @NotNull(message = "idcliente.notnull")
    private Integer id;
    @NotNull(message = "nomecliente.notnull")
    private String nome;

}
