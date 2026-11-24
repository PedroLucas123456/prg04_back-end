package br.com.ifba.prg04backend.repository;

import br.com.ifba.prg04backend.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
