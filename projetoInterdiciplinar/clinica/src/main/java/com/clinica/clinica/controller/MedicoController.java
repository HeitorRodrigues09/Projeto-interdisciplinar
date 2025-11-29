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

import com.clinica.clinica.entity.Medico;
import com.clinica.clinica.service.MedicoService;

@Controller
@RequestMapping("/medicos")
public class MedicoController{

    @Autowired
    private MedicoService medicoService;

    //Salvar
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Medico medico) {
        medicoService.save(medico);
        return "redirect:/medicos/listar";
    }

    //Listar
    @GetMapping("/listar")
    public String listar(Model model) {
        List<Medico> medicos = medicoService.findAll();
        model.addAttribute("medicos", medicos);
        return "medico/listaMedico";
    }

    //Criar
    @GetMapping("/criar")
    public String criarform(Model model) {
        model.addAttribute("medico", new Medico());
        return "medico/formularioMedico";
    }

    //Excluir
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Integer id) {
        medicoService.deleteById(id);
        return "redirect:/medicos/listar";
    }

    //Editar
    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Integer id, Model model) {
        Medico medico = medicoService.findById(id);
        model.addAttribute("medico", medico);
        return "medico/formularioMedico";
    }

}