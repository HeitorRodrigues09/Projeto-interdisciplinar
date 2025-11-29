package com.clinica.clinica.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Medico{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idMedico;

    @Column(nullable = false, length = 40)
    private String nomeMedico;

    @Column(nullable = false, length = 6)
    private Integer crmMedico;

    @Column(nullable = false, length = 40)
    private String especialidadeMedico;

}