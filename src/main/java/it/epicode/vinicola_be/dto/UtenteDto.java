package it.epicode.vinicola_be.dto;

import it.epicode.vinicola_be.enumeration.Ruolo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class UtenteDto {

//    @NotEmpty(message="il nome non può essere vuoto")
//    private String nome;
//
//    @NotEmpty(message = "il cognome è obbligatorio")
//    private String cognome;

    @Email(message = "Inserisci un indirizzo email valido")
    @NotEmpty(message="email non può essere vuoto")
    private String email;

    private String password;

    private Ruolo ruolo;

    private String numeroTelefono;
}
