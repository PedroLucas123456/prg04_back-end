package br.com.ifba.usuario.service;

import br.com.ifba.infrastructure.exception.BusinessException;
import br.com.ifba.infrastructure.mapper.ObjectMapperUtil;
import br.com.ifba.usuario.dao.UsuarioIDao;
import br.com.ifba.usuario.dto.UsuarioGetResponseDto;
import br.com.ifba.usuario.dto.UsuarioPostRequestDto;
import br.com.ifba.usuario.entity.Usuario;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService implements UsuarioIService {

    private final UsuarioIDao dao;

    public UsuarioService(UsuarioIDao dao) {
        this.dao = dao;
    }

    // GET - Listar todos
    @Override
    @Transactional(readOnly = true)
    public List<UsuarioGetResponseDto> listarTodos() {

        return dao.findAll()
                .stream()
                .map(ObjectMapperUtil::toGetResponseDto)
                .toList();
    }

    // GET - Buscar por ID
    @Override
    @Transactional(readOnly = true)
    public UsuarioGetResponseDto buscarPorId(Long id) {

        Usuario usuario = dao.findById(id)
                .orElseThrow(() ->
                        new BusinessException(
                                "Usuário não encontrado com ID: " + id
                        )
                );

        return ObjectMapperUtil.toGetResponseDto(usuario);
    }

    // POST - Cadastrar (escrita)
    @Override
    @Transactional
    public UsuarioGetResponseDto cadastrar(UsuarioPostRequestDto dto) {

        Usuario usuario = ObjectMapperUtil.toEntity(dto);

        Usuario usuarioSalvo = dao.save(usuario);

        return ObjectMapperUtil.toGetResponseDto(usuarioSalvo);
    }

    // PUT - Atualizar (escrita)
    @Override
    @Transactional
    public UsuarioGetResponseDto atualizar(
            Long id,
            UsuarioPostRequestDto dto) {

        Usuario usuario = dao.findById(id)
                .orElseThrow(() ->
                        new BusinessException(
                                "Usuário não encontrado com ID: " + id
                        )
                );

        ObjectMapperUtil.updateEntity(usuario, dto);

        Usuario usuarioAtualizado = dao.save(usuario);

        return ObjectMapperUtil.toGetResponseDto(usuarioAtualizado);
    }

    // DELETE - Excluir (escrita)
    @Override
    @Transactional
    public void excluir(Long id) {

        Usuario usuario = dao.findById(id)
                .orElseThrow(() ->
                        new BusinessException(
                                "Usuário não encontrado com ID: " + id
                        )
                );

        dao.delete(usuario);
    }
}