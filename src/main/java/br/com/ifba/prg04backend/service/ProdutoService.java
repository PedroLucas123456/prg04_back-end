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

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    // GET - Listar todos
    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    // GET - Buscar por ID
    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Produto não encontrado: " + id
                ));
    }

    // POST - Cadastrar
    public Produto cadastrar(Produto produto) {
        return repository.save(produto);
    }

    // PUT - Atualizar
    public Produto atualizar(Long id, Produto produto) {

        Produto produtoExistente = buscarPorId(id);

        produtoExistente.setNome(produto.getNome());
        produtoExistente.setDescricao(produto.getDescricao());
        produtoExistente.setPreco(produto.getPreco());
        produtoExistente.setEstoque(produto.getEstoque());

        return repository.save(produtoExistente);
    }

    // DELETE - Excluir
    public void excluir(Long id) {
        Produto produto = buscarPorId(id);
        repository.delete(produto);
    }
}