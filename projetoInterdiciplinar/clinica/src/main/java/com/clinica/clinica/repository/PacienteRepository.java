package com.clinica.clinica.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clinica.clinica.entity.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, Integer>{

}