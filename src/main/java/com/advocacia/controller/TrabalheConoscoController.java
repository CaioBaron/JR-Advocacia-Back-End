package com.advocacia.controller;

import com.advocacia.model.TrabalheConoscoModel;
import com.advocacia.service.TrabalheConoscoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/trabalhe-conosco")
@CrossOrigin(origins = "http://localhost:5173")
public class TrabalheConoscoController {

    @Autowired
    private TrabalheConoscoService service;

    @PostMapping
    public ResponseEntity<TrabalheConoscoModel> create(@RequestBody TrabalheConoscoModel model) {
        TrabalheConoscoModel savedModel = service.save(model);
        return new ResponseEntity<>(savedModel, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TrabalheConoscoModel>> getAll() {
        List<TrabalheConoscoModel> modelos = service.findAll();
        return new ResponseEntity<>(modelos, HttpStatus.OK);
    }
}