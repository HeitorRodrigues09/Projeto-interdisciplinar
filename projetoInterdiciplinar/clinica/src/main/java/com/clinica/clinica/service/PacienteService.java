package com.clinica.clinica.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clinica.clinica.entity.Paciente;
import com.clinica.clinica.repository.PacienteRepository;

@Service
public class PacienteService{

    @Autowired
    private PacienteRepository pacienteRepository;

    public Paciente save(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public List<Paciente> findAll(){
        return pacienteRepository.findAll();
    }

    public void deleteById(Integer id){
        pacienteRepository.deleteById(id);
    }

    public Paciente findById(Integer id){
        return pacienteRepository.findById(id).orElse(null);
    }

}