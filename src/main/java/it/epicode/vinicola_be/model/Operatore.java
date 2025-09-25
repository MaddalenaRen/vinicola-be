package it.epicode.vinicola_be.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@DiscriminatorValue("OPERATORE")
public class Operatore extends Utente {

    private String nome;
    private String cognome;
    private String reparto;


//    @OneToOne
//    @JoinColumn(name = "utente_id")
//    private Utente utente;

    @OneToMany(mappedBy = "operatore")
    private List<FaseProduzione> fasiGestite;

    @OneToMany(mappedBy = "operatore")
    @JsonIgnore
    private List<Ordine> ordiniGestiti;

}
