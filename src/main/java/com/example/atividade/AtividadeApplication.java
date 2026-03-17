package com.example.atividade;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.atividade.models.Aluno;
import com.example.atividade.models.Curso;
import com.example.atividade.repository.AlunoRepository;
import com.example.atividade.repository.CursoRepository;

@SpringBootApplication
public class AtividadeApplication {

	@Bean
	public CommandLineRunner init(
		@Autowired CursoRepository cursoRepository,
		@Autowired AlunoRepository alunoRepository) {
		return args -> {

			Curso curso1 = cursoRepository.inserir(
				new Curso(null, "ADS", null));

			Curso curso2 = cursoRepository.inserir(
				new Curso(null, "SI", null));

			alunoRepository.inserir(new Aluno(null, "João", curso1));
			alunoRepository.inserir(new Aluno(null, "Maria", curso2));
			
			System.out.println("Cursos:");
				cursoRepository.selecionarTodos()
					.forEach(System.out::println);
		
				System.out.println("Alunos:");
				alunoRepository.selecionarTodos()
					.forEach(System.out::println);

			};
	}

	public static void main(String[] args) {
		SpringApplication.run(AtividadeApplication.class, args);
	}

}
