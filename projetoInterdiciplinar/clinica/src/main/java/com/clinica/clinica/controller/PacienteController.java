package com.clinica.clinica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.clinica.clinica.entity.Paciente;
import com.clinica.clinica.service.PacienteService;

@Controller
@RequestMapping("/pacientes")
public class PacienteController{

    @Autowired
    private PacienteService pacienteService;

    //Salvar
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Paciente paciente) {
        pacienteService.save(paciente);
        return "redirect:/pacientes/listar";
    }

    //Listar
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Paciente> pacientes = pacienteService.findAll();
        model.addAttribute("pacientes", pacientes);
        return "paciente/listaPaciente";
    }

    //Criar
    @GetMapping("/criar")
    public String criarform(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "paciente/formularioPaciente";
    }

    //Excluir
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        pacienteService.deleteById(id);
        return "redirect:/pacientes/listar";
    }

    //Editar
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Paciente paciente = pacienteService.findById(id);
        model.addAttribute("paciente", paciente);
        return "paciente/formularioPaciente";
    }

}