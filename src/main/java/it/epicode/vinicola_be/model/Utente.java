package it.epicode.vinicola_be.model;

import it.epicode.vinicola_be.enumeration.Ruolo;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Data
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_utente")
public class Utente implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String numeroTelefono;

    @Enumerated(EnumType.STRING)
    private Ruolo ruolo;

//    @OneToOne(mappedBy = "utente", cascade = CascadeType.ALL)
//    private Operatore operatore;

    //nuovo campo per gestire il token di attivazione
    @Column(name = "activation_token")
    private String activationToken;

    //nuovo campo per sapere se l’utente è attivo
    @Column(name = "attivo")
    private Boolean attivo = false;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + ruolo.name()));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        //flag attivo per decidere se l’utente è abilitato
        return Boolean.TRUE.equals(attivo);
    }
}



