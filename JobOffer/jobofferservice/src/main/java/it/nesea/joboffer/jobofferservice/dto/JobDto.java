package it.nesea.joboffer.jobofferservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PROTECTED)
public class JobDto {

    Integer id;

    @NotNull(message = "dataApertura non può essere nulla")
    LocalDate dataApertura;

    LocalDate dataScadenza;

    @NotNull(message = "priorita non può essere nulla")
    String priorita;

    @NotNull(message = "dataInizioAttivita non può essere nulla")
    LocalDate dataInizioAttivita;

    LocalDate dataFineAttivita;

    @NotNull(message = "idCliente non può essere nullo")
    Short idCliente;

    String cliente; // Popolato dal microservizio gestione-commesse

    @NotNull(message = "pm non può essere nullo")
    @Size(max = 255, message = "pm non può superare i 255 caratteri")
    String pm;

    @NotNull(message = "descrizioneProgetto non può essere nulla")
    @Size(max = 3000, message = "descrizioneProgetto non può superare i 3000 caratteri")
    String descrizioneProgetto;

    @NotNull(message = "numeroRisorseRichieste non può essere nullo")
    Short numeroRisorseRichieste;

    @Size(max = 1000, message = "note non può superare i 1000 caratteri")
    String note;

    @NotNull(message = "stato non può essere nullo")
    String stato;

    Set<FiguraProfessionaleDto> figureProfessionali;
}