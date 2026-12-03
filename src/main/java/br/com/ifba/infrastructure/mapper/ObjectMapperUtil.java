package br.com.ifba.infrastructure.mapper;

import br.com.ifba.usuario.dto.UsuarioGetResponseDto;
import br.com.ifba.usuario.dto.UsuarioPostRequestDto;
import br.com.ifba.usuario.entity.Usuario;

public class ObjectMapperUtil {

    // Entity para DTO de resposta
    public static UsuarioGetResponseDto toGetResponseDto(Usuario usuario) {

        if (usuario == null) {
            return null;
        }

        UsuarioGetResponseDto dto = new UsuarioGetResponseDto();

        dto.setId(usuario.getId());
        dto.setNome(usuario.getNome());
        dto.setEmail(usuario.getEmail());

        return dto;
    }

    // DTO de requisição para Entity
    public static Usuario toEntity(UsuarioPostRequestDto dto) {

        if (dto == null) {
            return null;
        }

        Usuario usuario = new Usuario();

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());

        return usuario;
    }

    // Atualiza uma Entity existente
    public static void updateEntity(
            Usuario usuario,
            UsuarioPostRequestDto dto) {

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
    }
}