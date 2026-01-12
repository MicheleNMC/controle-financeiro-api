
package br.com.michele.controlefinanceiro.controller;

import br.com.michele.controlefinanceiro.service.RelatorioService;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relatorios")

public class RelatorioController {
        @Autowired
    private RelatorioService service;

    @GetMapping("/despesas/{ano}/{mes}")
    public BigDecimal despesasPorMes(@PathVariable int ano,
    @PathVariable int mes) {
        return service.totalDespesasPorMes(ano, mes);
    }

    @GetMapping("/receitas/{ano}/{mes}")
    public BigDecimal receitasPorMes(@PathVariable int ano,
    @PathVariable int mes) {
        return service.totalReceitasPorMes(ano, mes);
    }

    @GetMapping("/saldo/{ano}/{mes}")
    public BigDecimal saldoPorMes(@PathVariable int ano,
    @PathVariable int mes) {
        return service.saldoPorMes(ano, mes);
    }
  

    
}
