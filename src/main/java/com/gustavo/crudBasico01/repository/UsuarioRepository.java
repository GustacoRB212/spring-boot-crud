package com.gustavo.crudBasico01.repository;

import com.gustavo.crudBasico01.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
