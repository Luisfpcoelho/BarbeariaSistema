package com.projetoBarbearia.Barbearia.projeto.Service;

import com.projetoBarbearia.Barbearia.projeto.Entity.Usuario;
import com.projetoBarbearia.Barbearia.projeto.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario save(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public Usuario update(UUID id, Usuario updatedUser){
        Usuario existe = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + id));
        existe.setNome(updatedUser.getNome());
        existe.setEmail(updatedUser.getEmail());

        return usuarioRepository.save(existe);
    }

}
