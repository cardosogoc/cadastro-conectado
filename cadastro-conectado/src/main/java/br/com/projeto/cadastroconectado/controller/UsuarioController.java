package br.com.projeto.cadastroconectado.controller;

import br.com.projeto.cadastroconectado.model.dto.LoginDTO;
import br.com.projeto.cadastroconectado.model.entity.Usuario;
import br.com.projeto.cadastroconectado.model.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> listaUsuarios (){
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    @PostMapping
    public ResponseEntity<Usuario> criarUsuario(@RequestBody Usuario usuarioNovo){
        return ResponseEntity.ok(usuarioService.salvaUsuario(usuarioNovo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> editarUsuario( @PathVariable Integer id,
                                                  @RequestBody Usuario user) {
        return ResponseEntity.ok(usuarioService.editarUsuario(id, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirUsuario(@PathVariable Integer id) {
        usuarioService.excluirUsuario(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public ResponseEntity<Void> login(@RequestBody LoginDTO dto) {

        boolean validacao = usuarioService.validarSenha(dto.getEmail(), dto.getSenha());

        if (!validacao) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok().build();
    }
}
