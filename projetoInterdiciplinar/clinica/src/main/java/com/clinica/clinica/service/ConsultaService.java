package com.clinica.clinica.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clinica.clinica.dto.AgendaMedico;
import com.clinica.clinica.entity.Consulta;
import com.clinica.clinica.repository.ConsultaRepository;

@Service
public class ConsultaService{

    @Autowired
    private ConsultaRepository consultaRepository;

    public Consulta save(Consulta consulta) {
        return consultaRepository.save(consulta);
    }

    public List<Consulta> findAll(){
        return consultaRepository.findAll();
    }

    public void deleteById(Integer id){
        consultaRepository.deleteById(id);
    }

    public Consulta findById(Integer id){
        return consultaRepository.findById(id).orElse(null);
    }

    public List<AgendaMedico> buscarAgendaCompleta() {
        List<AgendaMedico> agendaMedicos = consultaRepository.buscarMedicosComAgenda();
        List<Consulta> todasConsultas = consultaRepository.findAll();
        Map<String, List<Consulta>> consultasAgrupadas = todasConsultas.stream()
            .collect(Collectors.groupingBy(c -> c.getMedico().getNomeMedico() + "|" + c.getMedico().getEspecialidadeMedico()));
        for (AgendaMedico dto : agendaMedicos) {
            String chave = dto.getNomeMedico() + "|" + dto.getEspecialidadeMedico();
            List<Consulta> consultasDoMedico = consultasAgrupadas.getOrDefault(chave, List.of());
            dto.setConsultas(consultasDoMedico);
        }
        return agendaMedicos;
    }

}