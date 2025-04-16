package it.nesea.nservices.joboffer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipologiaFiguraProfessionaleDto {
    private Short id;
    private String code;
    private String nome;
}