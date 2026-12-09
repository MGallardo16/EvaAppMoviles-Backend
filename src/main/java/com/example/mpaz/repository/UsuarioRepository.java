package com.example.mpaz.repository;

import com.example.mpaz.model.RolUsuario;
import com.example.mpaz.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByRut(String rut);
    List<Usuario> findByRol(RolUsuario rol);
}