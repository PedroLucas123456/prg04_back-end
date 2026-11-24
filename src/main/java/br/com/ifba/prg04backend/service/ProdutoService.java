package br.com.ifba.prg04backend.service;

import br.com.ifba.prg04backend.entity.Produto;
import br.com.ifba.prg04backend.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

n    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    // Listar todos os produtos
    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    // Buscar produto por ID
    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produto não encontrado: " + id));
    }
}
