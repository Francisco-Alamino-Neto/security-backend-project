package com.dm3.security.services;

import com.dm3.security.DTOs.UsuarioRequestDTO;
import com.dm3.security.DTOs.UsuarioResponseDTO;
import com.dm3.security.entities.Usuario;
import com.dm3.security.enums.Role;
import com.dm3.security.repositories.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO dto) {

        Usuario usuario = new Usuario();

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setRole(Role.ROLE_USER);

        usuarioRepository.save(usuario);

        return new UsuarioResponseDTO(usuario.getNome(), usuario.getEmail());
    }
}
