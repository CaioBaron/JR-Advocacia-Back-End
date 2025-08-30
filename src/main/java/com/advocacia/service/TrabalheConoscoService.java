package com.advocacia.service;

import com.advocacia.model.TrabalheConoscoModel;
import com.advocacia.repository.TrabalheConoscoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrabalheConoscoService {

    @Autowired
    private TrabalheConoscoRepository repository;

    public TrabalheConoscoModel save(TrabalheConoscoModel model) {
        return repository.save(model);
    }

    public List<TrabalheConoscoModel> findAll() {
        return repository.findAll();
    }
}