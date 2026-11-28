package com.example.mpaz.controller;

import com.example.mpaz.dto.LoginRequest;
import com.example.mpaz.model.Usuario;
import com.example.mpaz.repository.UsuarioRepository;
import com.example.mpaz.security.JwtUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Usuario usuario) {
        if (usuarioRepository.findByRut(usuario.getRut()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "El RUT ya está registrado."));
        }
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuarioRepository.save(usuario);
        return ResponseEntity.ok(Map.of("mensaje", "Usuario registrado exitosamente."));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        var foundUser = usuarioRepository.findByRut(request.getRut().trim());

        if (foundUser.isPresent() && passwordEncoder.matches(request.getPassword().trim(), foundUser.get().getPassword())) {
            Usuario u = foundUser.get();
            String token = jwtUtils.generateToken(u.getRut(), u.getRol().name());
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "usuario", u
            ));
        }

        return ResponseEntity.status(401).body(Map.of("mensaje", "RUT o contraseña incorrecta."));
    }
}