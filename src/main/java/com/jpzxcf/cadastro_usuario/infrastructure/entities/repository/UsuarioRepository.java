package com.jpzxcf.cadastro_usuario.infrastructure.entities.repository;

import com.jpzxcf.cadastro_usuario.infrastructure.entities.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    @Transactional //@Transactional = Em caso de erro, ele não deleta o email.
    void deleteByEmail(String email);
}
