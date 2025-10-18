package br.com.cassio.tarefa_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.cassio.tarefa_api.model.Tarefa;

// Interface que herda os comandos do JpaRepository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    
}