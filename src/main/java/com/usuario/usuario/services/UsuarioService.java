package com.usuario.usuario.services;

import com.usuario.usuario.entities.UsuarioEntity;
import com.usuario.usuario.repository.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;


    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioEntity create(UsuarioEntity usuarioEntity) {
        if (usuarioRepository.findByEmail(usuarioEntity.getEmail()).isPresent()) {
            throw new RuntimeException("Email já cadastrado");
        }
        return usuarioRepository.save(usuarioEntity);
    }

    public Optional<UsuarioEntity> buscarPorId(Long id) {
        return usuarioRepository.findById(id);

    }

    public List<UsuarioEntity> listarUsuario() {
        return usuarioRepository.findAll();
    }

    public UsuarioEntity atualizarUsuario(UsuarioEntity usuarioEntity) {
        UsuarioEntity usuario = usuarioRepository.findById(usuarioEntity.getId()).get();
        usuario.setNome(usuarioEntity.getNome());
        return usuarioRepository.save(usuario);
    }

    public void deletebyId(Long id) {
        usuarioRepository.deleteById(id);
    }




}
