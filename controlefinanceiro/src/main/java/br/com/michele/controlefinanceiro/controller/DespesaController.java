package br.com.michele.controlefinanceiro.controller;

import br.com.michele.controlefinanceiro.model.Despesa;
import br.com.michele.controlefinanceiro.service.DespesaService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/despesas")
public class DespesaController {

    @Autowired
    private DespesaService service;
    
    @Operation(summary = "Criar uma nova despesa")

    @PostMapping
    public Despesa criar(@RequestBody Despesa despesa) {
        return service.salvar(despesa);
    }
    
    @Operation(summary = "Listar todas as despesas")

    @GetMapping
    public List<Despesa> listar() {
        return service.listar();
    }
}