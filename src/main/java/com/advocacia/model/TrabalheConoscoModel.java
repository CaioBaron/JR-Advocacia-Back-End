package com.advocacia.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

@Data
@Document(collection = "trabalhe_conosco")
public class TrabalheConoscoModel {

    @Id
    private String id;
    private String nome;
    private String email;
    private String telefone;
    private String cargoDesejado;
    private String experiencia;
}