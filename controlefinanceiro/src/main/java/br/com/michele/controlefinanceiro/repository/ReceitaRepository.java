package br.com.michele.controlefinanceiro.repository;

import br.com.michele.controlefinanceiro.model.Receita;
import java.math.BigDecimal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReceitaRepository extends JpaRepository<Receita, Long> {
    @Query("""
    SELECT COALESCE(SUM(r.valor), 0)
    FROM Receita r
    WHERE YEAR(r.data) = :ano AND MONTH(r.data) = :mes
""")
    BigDecimal totalReceitasPorMes(@Param("ano") int ano,
    @Param("mes")int mes);        
    
}