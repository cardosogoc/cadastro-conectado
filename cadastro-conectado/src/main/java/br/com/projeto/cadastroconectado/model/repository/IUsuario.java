package br.com.projeto.cadastroconectado.model.repository;

import br.com.projeto.cadastroconectado.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuario extends JpaRepository<Usuario, Integer> {

}
