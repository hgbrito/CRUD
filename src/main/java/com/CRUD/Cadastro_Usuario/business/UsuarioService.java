package com.CRUD.Cadastro_Usuario.business;

import org.springframework.stereotype.Service;

import com.CRUD.Cadastro_Usuario.infrastructure.entitys.Usuario;
import com.CRUD.Cadastro_Usuario.infrastructure.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.repository = usuarioRepository;
    }

    public void saveUser(Usuario usuario) {
        repository.saveAndFlush(usuario);
    }

    public Usuario findUserByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(
            () -> new RuntimeException("Email não encontrado"));
        
    }

    public void deleteUserByEmail(String email) {
        repository.deleteByEmail(email);

    }

    public void updateUserById(Integer id, Usuario usuario) {
        Usuario usuarioEntity = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));


        Usuario updatedUser = Usuario.builder()
                .id(usuarioEntity.getId())
                .email(usuario.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
                .name(usuario.getName() != null ? usuario.getName() : usuarioEntity.getName())
                .password(usuario.getPassword() != null ? usuario.getPassword() : usuarioEntity.getPassword())
                .build();
        
        repository.saveAndFlush(updatedUser);

    }

}
