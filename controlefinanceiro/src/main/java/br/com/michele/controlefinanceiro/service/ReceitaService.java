package br.com.michele.controlefinanceiro.service;

import br.com.michele.controlefinanceiro.model.Receita;
import br.com.michele.controlefinanceiro.repository.ReceitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReceitaService {

    @Autowired
    private ReceitaRepository repository;

    public Receita salvar(Receita receita) {
        return repository.save(receita);
    }

    public List<Receita> listar() {
        return repository.findAll();
    }
}