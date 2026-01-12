package br.com.michele.controlefinanceiro.service;

import br.com.michele.controlefinanceiro.model.Despesa;
import br.com.michele.controlefinanceiro.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DespesaService {

    @Autowired
    private DespesaRepository repository;

    public Despesa salvar(Despesa despesa) {
        return repository.save(despesa);
    }

    public List<Despesa> listar() {
        return repository.findAll();
    }
}