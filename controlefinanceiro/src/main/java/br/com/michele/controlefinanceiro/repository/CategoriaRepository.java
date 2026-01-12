package br.com.michele.controlefinanceiro.repository;

import br.com.michele.controlefinanceiro.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}