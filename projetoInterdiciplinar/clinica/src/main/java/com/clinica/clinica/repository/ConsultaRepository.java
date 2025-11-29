package com.clinica.clinica.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.clinica.clinica.dto.AgendaMedico;
import com.clinica.clinica.entity.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Integer> {

    // // Método para buscar nome e especialidade do médico (únicos) a partir da Consulta
    // @Query é o ponto de replicação da image_68305a.png
    @Query("SELECT DISTINCT new com.clinica.clinica.dto.AgendaMedico(" +
           "c.medico.nomeMedico, c.medico.especialidadeMedico) " +
           "FROM Consulta c")
    List<AgendaMedico> buscarMedicosComAgenda();
    
    // Método auxiliar para buscar todas as consultas (usado no Service para agrupar)
    List<Consulta> findAll();
}