package br.com.projeto.cadastroconectado.model.service;

import br.com.projeto.cadastroconectado.model.entity.Usuario;
import br.com.projeto.cadastroconectado.model.repository.IUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {


    private IUsuario repository;
    private PasswordEncoder encoder;

    public UsuarioService(IUsuario repository){
        this.repository = repository;
        this.encoder = new BCryptPasswordEncoder();
    }

    public List<Usuario> listarUsuarios(){
        return repository.findAll();
    }

    public Usuario salvaUsuario(Usuario usuarioNovo){
        String senhaCriptografada = this.encoder.encode(usuarioNovo.getSenha());
        usuarioNovo.setSenha(senhaCriptografada);
        return repository.save(usuarioNovo);
    }

    public Usuario editarUsuario(Integer id, Usuario user) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (user.getNome() != null) {
            usuario.setNome(user.getNome());
        }

        if (user.getEmail() != null) {
            usuario.setEmail(user.getEmail());
        }

        if (user.getSenha() != null && !user.getSenha().isBlank()) {
            String senhaCriptografada = encoder.encode(user.getSenha());
            usuario.setSenha(senhaCriptografada);
        }

        return repository.save(usuario);
    }

    public void excluirUsuario(Integer id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        repository.delete(usuario);
    }

    public boolean validarSenha(String email, String senhaDigitada) {

        Usuario usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        return encoder.matches(senhaDigitada, usuario.getSenha());
    }
}
