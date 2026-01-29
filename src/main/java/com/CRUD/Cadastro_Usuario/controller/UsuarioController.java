package com.CRUD.Cadastro_Usuario.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CRUD.Cadastro_Usuario.business.UsuarioService;
import com.CRUD.Cadastro_Usuario.infrastructure.entitys.Usuario;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> saveUser (@RequestBody Usuario usuario){
        usuarioService.saveUser(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> findUserByEmail(@RequestParam String email){
        return ResponseEntity.ok(usuarioService.findUserByEmail(email));
    }

    
    @DeleteMapping
    public ResponseEntity<Void> deleteUserByEmail(@RequestParam String email){
        usuarioService.deleteUserByEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> updateUserById(@RequestParam Integer id,
                                               @RequestBody Usuario usuario) {
    
        usuarioService.updateUserById(id, usuario);
        return ResponseEntity.ok().build();

    }

}
                                        
    

