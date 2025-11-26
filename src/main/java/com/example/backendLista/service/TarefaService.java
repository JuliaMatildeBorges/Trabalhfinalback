package com.example.backendLista.service;

import com.example.backendLista.dto.TarefaDTO;
import com.example.backendLista.dto.TarefaListaDTO;
import com.example.backendLista.model.TarefaModel;
import com.example.backendLista.repository.TarefaRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TarefaService {

    @Autowired
    private TarefaRespository tarefaRespository;

    public TarefaModel cadastrarTarefa(TarefaDTO dto){
        TarefaModel novaTarefa = new TarefaModel();
        novaTarefa.setTitulo(dto.titulo());
        novaTarefa.setDescricao(dto.descricao());
        novaTarefa.setData(dto.data());

        return tarefaRespository.save(novaTarefa);
    }


    // Listar tarefas

    public List<TarefaListaDTO> listarTarefas(){
        List<TarefaModel>tarefas = tarefaRespository.findAll();
        return tarefas.stream().map(tarefaModel ->
                new TarefaListaDTO(
                        tarefaModel.getId(),
                        tarefaModel.getTitulo(),
                        tarefaModel.getDescricao(),
                        tarefaModel.getData()
                )
                ).collect(Collectors.toList());
    }

    // Deletar tarefas

    public void deletarTarefa(Long id){
        boolean existe = tarefaRespository.existsById(id);

        if(!existe){
            throw new RuntimeException("Usuário não encontrado");
        }

        tarefaRespository.deleteById(id);
    }

    // alterar tarefa

    public void atualizarTarefa(Long id, TarefaDTO tarefaDTO){
        Optional<TarefaModel> optionalTarefa = tarefaRespository.findById(id);

        if(optionalTarefa.isEmpty()){
            throw new RuntimeException("Tarefa não encontrada");
        }

        TarefaModel tarefaExistente = optionalTarefa.get();

        tarefaExistente.setTitulo(tarefaDTO.titulo());
        tarefaExistente.setDescricao(tarefaDTO.descricao());
        tarefaExistente.setData(tarefaDTO.data());

        tarefaRespository.save(tarefaExistente);
    }

}
