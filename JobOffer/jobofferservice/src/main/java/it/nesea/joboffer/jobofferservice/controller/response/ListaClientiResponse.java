package it.nesea.joboffer.jobofferservice.controller.response;

import it.nesea.joboffer.jobofferservice.database.model.Cliente;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class ListaClientiResponse {

    List<Cliente> listaClienti;
}
