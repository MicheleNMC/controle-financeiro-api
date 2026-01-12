package br.com.michele.controlefinanceiro.controller;

import br.com.michele.controlefinanceiro.model.Receita;
import br.com.michele.controlefinanceiro.service.ReceitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/receitas")
public class ReceitaController {

    @Autowired
    private ReceitaService service;

    @PostMapping
    public Receita criar(@RequestBody Receita receita) {
        return service.salvar(receita);
    }

    @GetMapping
    public List<Receita> listar() {
        return service.listar();
    }
}