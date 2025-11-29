package com.clinica.clinica.dto;

import java.util.List;
import com.clinica.clinica.entity.Consulta; 

public class AgendaMedico {

    private String nomeMedico;
    private String especialidadeMedico;
    private List<Consulta> consultas;

    // CONSTRUTOR PARA PROJEÇÃO: Recebe apenas os campos simples.
    public AgendaMedico(String nomeMedico, String especialidadeMedico) {
        this.nomeMedico = nomeMedico;
        this.especialidadeMedico = especialidadeMedico;
    }

    // GETTERS
    public String getNomeMedico() { return nomeMedico; }
    public String getEspecialidadeMedico() { return especialidadeMedico; }
    public List<Consulta> getConsultas() { return consultas; }

    // SETTER (Essencial para o Service adicionar as consultas agrupadas)
    public void setConsultas(List<Consulta> consultas) {
        this.consultas = consultas;
    }
}