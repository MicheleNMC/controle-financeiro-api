
package br.com.michele.controlefinanceiro.service;

import br.com.michele.controlefinanceiro.repository.DespesaRepository;
import br.com.michele.controlefinanceiro.repository.ReceitaRepository;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RelatorioService {
    
    @Autowired
    private DespesaRepository despesaRepository;

    @Autowired
    private ReceitaRepository receitaRepository;

    public BigDecimal totalDespesasPorMes(int ano,int mes) {
        return despesaRepository.totalDespesasPorMes(ano,mes);
    }

    public BigDecimal totalReceitasPorMes(int ano, int mes) {
    return receitaRepository.totalReceitasPorMes(ano, mes);
}


    public BigDecimal saldoPorMes(int ano, int mes) {
        return totalReceitasPorMes(ano, mes).subtract(totalDespesasPorMes(ano, mes));
    }
}        
    


