package br.com.projeto.cadastroconectado.model.service;

import br.com.projeto.cadastroconectado.model.Usuario;
import br.com.projeto.cadastroconectado.model.repository.IUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private IUsuario repository;

    public List<Usuario> listarUsuarios(){
        return repository.findAll();
    }

    public Usuario salvaUsuario(Usuario usuarioNovo){
        return repository.save(usuarioNovo);
    }

    public Usuario editarUsuario(Integer id, Usuario user){
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (user.getNome() != null) {
            usuario.setNome(user.getNome());
        }

        if (user.getEmail() != null) {
            usuario.setEmail(user.getEmail());
        }

        if (user.getSenha() != null) {
            usuario.setSenha(user.getSenha());
        }

        return repository.save(usuario);
    }

    public void excluirUsuario(Integer id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        repository.delete(usuario);
    }

}
