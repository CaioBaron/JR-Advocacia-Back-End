package com.advocacia.controller;

import com.advocacia.model.ContatoModel;
import com.advocacia.service.ContatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contato")
@CrossOrigin(origins = "http://localhost:5173")
public class ContatoController {

    @Autowired
    private ContatoService contatoService;

    @PostMapping
    public ResponseEntity<String> enviarMensagem(@RequestBody ContatoModel contato) {
        try {
            // Chama o serviço para enviar o e-mail
            contatoService.sendEmail(contato);
            // Retorna uma resposta de sucesso detalhada
            return ResponseEntity.ok("E-mail enviado com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Erro ao enviar o e-mail.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}