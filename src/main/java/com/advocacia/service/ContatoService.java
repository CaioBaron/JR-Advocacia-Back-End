package com.advocacia.service;

import com.advocacia.model.ContatoModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ContatoService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(ContatoModel contato) {
        SimpleMailMessage message = new SimpleMailMessage();

        // O remetente do e-mail é você, usando o e-mail da sua conta do Gmail
        message.setFrom("baroncaio1@gmail.com");

        // O destinatário do e-mail é o endereço fornecido pelo usuário no formulário
        message.setTo(contato.getEmail());

        // O assunto do e-mail. Você pode manter o assunto dinâmico
        message.setSubject("Resposta: " + contato.getAssunto());

        // Constrói o corpo do e-mail
        String emailBody = "Olá " + contato.getNome() + ",\n\n" +
                "Recebemos sua mensagem com o seguinte conteúdo:\n\n" +
                "Assunto: " + contato.getAssunto() + "\n" +
                "Mensagem: " + contato.getMensagem() + "\n\n" +
                "Agradecemos o seu contato e em breve retornaremos a você.\n\n" +
                "Atenciosamente,\n" +
                "JR Advocacia.";

        message.setText(emailBody);

        mailSender.send(message);
    }
}