package com.example.atividade.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.atividade.models.Aluno;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class AlunoRepository {

    @Autowired
    private EntityManager entityManager;

    @Transactional
    public Aluno inserir(Aluno aluno) {
        return entityManager.merge(aluno);
    }

    public List<Aluno> selecionarTodos() {
        return entityManager.createQuery(
            "FROM Aluno", Aluno.class).getResultList();
    }

    public Aluno selecionarPorId(Long id) {
        return entityManager.find(Aluno.class, id);
    }

    @Transactional
    public Aluno editar(Aluno aluno) {
        return entityManager.merge(aluno);
    }

    @Transactional
    public Aluno excluir(Long id) {
        Aluno aluno = selecionarPorId(id);
        if (aluno != null) {
            entityManager.remove(aluno);
        }
        return aluno;
    }
}
