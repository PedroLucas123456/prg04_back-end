package br.com.ifba.usuario.service;

import br.com.ifba.usuario.dto.UsuarioGetResponseDto;
import br.com.ifba.usuario.dto.UsuarioPostRequestDto;

import java.util.List;

public interface UsuarioIService {

    List<UsuarioGetResponseDto> listarTodos();

    UsuarioGetResponseDto buscarPorId(Long id);

    UsuarioGetResponseDto cadastrar(UsuarioPostRequestDto dto);

    UsuarioGetResponseDto atualizar(Long id, UsuarioPostRequestDto dto);

    void excluir(Long id);
}