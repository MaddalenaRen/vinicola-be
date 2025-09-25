package it.epicode.vinicola_be.controller;

import it.epicode.vinicola_be.dto.LoginDto;
import it.epicode.vinicola_be.dto.UtenteDto;
import it.epicode.vinicola_be.exception.NotFoundException;
import it.epicode.vinicola_be.model.Utente;
import it.epicode.vinicola_be.repository.UtenteRepository;
import it.epicode.vinicola_be.service.AuthService;
import it.epicode.vinicola_be.service.UtenteService;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import it.epicode.vinicola_be.dto.SetPasswordRequestDto;

@RestController
public class AuthController {

    @Autowired
    private UtenteService utenteService;

    @Autowired
    private AuthService authService;

    @Autowired
    private UtenteRepository utenteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/auth/register")
    public Utente register(@RequestBody @Validated UtenteDto utenteDto, BindingResult bindingResult) throws ValidationException, NotFoundException {
        if(bindingResult.hasErrors()){
            throw new ValidationException(bindingResult.getAllErrors().stream()
                    .map(objectError -> objectError.getDefaultMessage())
                    .reduce("", (e,s) -> e+s));
        }
        return utenteService.saveUtente(utenteDto);
    }

//    @PostMapping("/auth/activate")
//    public String activateAndSetPassword(@RequestParam String token, @RequestParam String password) {
//        return authService.activateUser(token, password);
//    }

    @PostMapping("/auth/set-password")
    public ResponseEntity<String> setPassword(@RequestBody SetPasswordRequestDto request) {
        Utente utente = utenteRepository.findByActivationToken(request.getToken())
                .orElseThrow(() -> new NotFoundException("Token non valido o scaduto"));

        utente.setPassword(passwordEncoder.encode(request.getNewPassword()));
        utente.setActivationToken(null);
        utente.setAttivo(true);

        utenteRepository.save(utente);

        return ResponseEntity.ok("Password aggiornata con successo!");
    }

    @PostMapping("/auth/login")
    public String login(@RequestBody @Validated LoginDto loginDto, BindingResult bindingResult) throws ValidationException, NotFoundException {
        System.out.println("Chiamata POST /auth/login ricevuta");
        System.out.println("LoginDto: " + loginDto.getEmail() + " / " + loginDto.getPassword());
        if (bindingResult.hasErrors()) {
            throw new ValidationException(bindingResult.getAllErrors().stream()
                    .map(objectError -> objectError.getDefaultMessage())
                    .reduce("", (e, s) -> e + s));
        }

        return authService.login(loginDto);
    }
}
