package com.usuario.usuario.controllers;

import com.usuario.usuario.entities.UsuarioEntity;
import com.usuario.usuario.repository.UsuarioRepository;
import com.usuario.usuario.services.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/users")
public class UsuarioController {

    private UsuarioService usuarioService;
    public UsuarioController(UsuarioService usuarioService, UsuarioRepository usuarioRepository) {
        this.usuarioService = usuarioService;

    }
    @PostMapping
    public UsuarioEntity adicionarUsuario(@RequestBody UsuarioEntity usuarioEntity) {
        return usuarioService.create(usuarioEntity);
    }

    @GetMapping
    public List<UsuarioEntity> listarUsuarios(Long id) {
        return usuarioService.listarUsuario();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<UsuarioEntity>> buscarUsuarioPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id) {
        usuarioService.deletebyId(id);
        return ResponseEntity.ok().build();
    }


}
