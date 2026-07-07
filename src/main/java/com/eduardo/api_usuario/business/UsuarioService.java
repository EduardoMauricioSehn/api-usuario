package com.eduardo.api_usuario.business;

import com.eduardo.api_usuario.infrastructure.entities.Usuario;
import com.eduardo.api_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario salvarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> buscarUsuarios(){
        return usuarioRepository.findAll();
    }

    public Usuario atualizarUsuario (Usuario usuario){
        Optional<Usuario> usuarioExiste = usuarioRepository.findById(usuario.getId());

        if (usuarioExiste.isPresent()){
            return usuarioRepository.save(usuario);
        }

        return new Usuario();
    }

    public void deletarUsuario(String id){
        usuarioRepository.deleteById(id);
    }

}