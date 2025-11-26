package com.example.backendLista.repository;

import com.example.backendLista.model.TarefaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRespository extends JpaRepository<TarefaModel, Long> {
}
