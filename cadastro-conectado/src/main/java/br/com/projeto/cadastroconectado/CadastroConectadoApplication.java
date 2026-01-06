package br.com.projeto.cadastroconectado;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;

import java.security.Security;

@SpringBootApplication
public class CadastroConectadoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CadastroConectadoApplication.class, args);
	}

}
