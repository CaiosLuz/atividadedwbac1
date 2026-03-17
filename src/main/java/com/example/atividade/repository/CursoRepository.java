package com.example.atividade.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.atividade.models.Curso;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class CursoRepository {
    @Autowired
    private EntityManager entityManager;
    
    @Transactional
    public Curso inserir(Curso curso) {
        return entityManager.merge(curso);
    }

    public List<Curso> selecionarTodos() {
        return entityManager.createQuery(
            "FROM Curso", Curso.class).getResultList();
    }

    public Curso selecionarPorId(Long id) {
        return entityManager.find(Curso.class, id);
    }

    @Transactional
    public Curso editar(Curso curso) {
        return entityManager.merge(curso);
    }

    @Transactional
    public Curso excluir(Long id) {
        Curso curso = selecionarPorId(id);
        if (curso != null) {
            entityManager.remove(curso);
        }
        return curso;
    }

}
