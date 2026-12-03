package br.com.ifba.usuario.dao;

import br.com.ifba.usuario.entity.Usuario;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioIDao extends JpaRepository<Usuario, Long> {
}