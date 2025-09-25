package it.epicode.vinicola_be.repository;

import it.epicode.vinicola_be.enumeration.Ruolo;
import it.epicode.vinicola_be.model.Operatore;
import it.epicode.vinicola_be.model.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UtenteRepository extends JpaRepository<Utente,Long> {

    Optional<Utente> findByEmail(String email);
    boolean existsByEmail(String email);
    List<Operatore> findByRuolo(Ruolo ruolo);
    Optional<Utente> findByActivationToken(String activationToken);
}
