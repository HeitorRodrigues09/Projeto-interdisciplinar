package com.clinica.clinica.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Paciente{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idPaciente;

    @Column(nullable = false, length = 40)
    private String nomePaciente;

    @Column(nullable = false, length = 40)
    private String enderecoPaciente;

    @Column(nullable = false, length = 20)
    private String telefonePaciente;

}