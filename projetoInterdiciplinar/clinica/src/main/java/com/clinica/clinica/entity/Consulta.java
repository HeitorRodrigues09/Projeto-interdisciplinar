package com.clinica.clinica.entity;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Consulta{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idConsulta;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(nullable = false)
    private LocalDateTime dataehoraConsulta;

    @Column(nullable = false, length = 500)
    private String observacoesConsulta;

    @ManyToOne
    @JoinColumn(name = "idPacienteFk", nullable = false)
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "idMedicoFk", nullable = false)
    private Medico medico;

}