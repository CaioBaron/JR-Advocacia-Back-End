package com.advocacia.repository;

import com.advocacia.model.TrabalheConoscoModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrabalheConoscoRepository extends MongoRepository<TrabalheConoscoModel, String> {
}