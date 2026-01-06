package br.com.projeto.cadastroconectado.model.repository;

import br.com.projeto.cadastroconectado.model.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUsuario extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);
}
