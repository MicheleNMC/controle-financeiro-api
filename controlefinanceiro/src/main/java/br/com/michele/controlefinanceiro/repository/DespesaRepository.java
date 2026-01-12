package br.com.michele.controlefinanceiro.repository;

import br.com.michele.controlefinanceiro.model.Despesa;
import java.math.BigDecimal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DespesaRepository extends JpaRepository<Despesa, Long> {
    @Query("""
    SELECT COALESCE(SUM(d.valor), 0)
    FROM Despesa d
    WHERE YEAR(d.data) = :ano AND MONTH(d.data) = :mes
""")
    BigDecimal totalDespesasPorMes(@Param("ano") int ano,
    @Param("mes")int mes);        

}