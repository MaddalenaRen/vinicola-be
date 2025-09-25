package it.epicode.vinicola_be.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.UniqueElements;

@Data
public class OperatoreDto extends UtenteDto {

    @NotEmpty(message="il nome non può essere vuoto")
    private String nome;

    @NotEmpty(message = "il cognome è obbligatorio")
    private String cognome;

    @NotEmpty(message = "il reparto è obbligatorio")
    private String reparto;




}
