package it.epicode.vinicola_be.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendActivationMail(String destinatario, String nome, String token) {
        String link = "http://localhost:5173/#/set-password?token=" + token;
        String subject = "Attiva il tuo account";
        String text = "Ciao " + nome + ",\n\n" +
                "Per attivare il tuo account e impostare la password clicca sul link:\n" +
                link + "\n\nGrazie!";

        send("noreply@vinicola.it", destinatario, subject, text);
    }

    private void send(String mittente, String destinatario, String oggetto, String testo) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(mittente);
        message.setTo(destinatario);
        message.setSubject(oggetto);
        message.setText(testo);
        mailSender.send(message);
    }
}

