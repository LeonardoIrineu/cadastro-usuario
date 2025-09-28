package com.leonardoizidoro.cadastro_usuario.controller;

import com.leonardoizidoro.cadastro_usuario.business.UsuarioService;
import com.leonardoizidoro.cadastro_usuario.infrastructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    public final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario){
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario>buscarUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void>deletarUsuarioPorEmail(@RequestParam String email){
        usuarioService.deletarUsuaruiPorEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarUsuariPorId(@RequestParam Integer id,@RequestBody Usuario usuario){
        usuarioService.autualizarUsuario(id, usuario);
        return ResponseEntity.ok().build();
    }

}
