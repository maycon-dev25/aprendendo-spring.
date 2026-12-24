package com.javanauta.aprendendospring;

import com.javanauta.aprendendospring.infrastructure.entity.Usuario;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class AprendendoSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(AprendendoSpringApplication.class, args);
//		Usuario joao = new Usuario();
//		joao.setNome("Joao");
//		joao.setEmail("joaodasilva@hotmail.com");
//		joao.setSenha("joao321");
//
//		System.out.println(joao.getNome());
//		joao.setNome("Joao Da Silva");
//		System.out.println(joao.getNome());
	}
}