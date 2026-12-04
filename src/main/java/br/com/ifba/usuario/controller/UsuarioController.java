package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.dto.UsuarioGetResponseDto;
import br.com.ifba.usuario.dto.UsuarioPostRequestDto;
import br.com.ifba.usuario.service.UsuarioIService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioIService service;

    public UsuarioController(UsuarioIService service) {
        this.service = service;
    }

    // GET - Listar todos
    @GetMapping
    public ResponseEntity<List<UsuarioGetResponseDto>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    // GET - Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioGetResponseDto> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // POST - Cadastrar
    @PostMapping
    public ResponseEntity<UsuarioGetResponseDto> cadastrar(
            @Valid @RequestBody UsuarioPostRequestDto dto) {

        UsuarioGetResponseDto usuario = service.cadastrar(dto);

        return ResponseEntity.status(201).body(usuario);
    }

    // PUT - Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioGetResponseDto> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioPostRequestDto dto) {

        UsuarioGetResponseDto usuario = service.atualizar(id, dto);

        return ResponseEntity.ok(usuario);
    }

    // DELETE - Excluir
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }
}