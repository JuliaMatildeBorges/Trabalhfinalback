package com.example.backendLista.controller;

import com.example.backendLista.dto.TarefaDTO;
import com.example.backendLista.dto.TarefaListaDTO;
import com.example.backendLista.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class MeuController {

    @Autowired
    private TarefaService tarefaService;

    @DeleteMapping("/deletarTarefa/{id}")
    public ResponseEntity<String> deletarTarefa(@PathVariable Long id){

        try{
            tarefaService.deletarTarefa(id);
            return ResponseEntity.ok("Tarefa deletada com sucesso");
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro ao deletar o usuário. Verifique os dados e tente novamente");
        }


    }


    @PostMapping("/cadastro/tarefa")
    public ResponseEntity<String> cadastroTarefa(@RequestBody TarefaDTO tarefa){

        try{
            tarefaService.cadastrarTarefa(tarefa);
            String mensagemSucesso = "Tarefa registrada com sucesso";
            return ResponseEntity.status(HttpStatus.OK).body(mensagemSucesso);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro ao registrar: " + e.getMessage());
        }
    }


    @GetMapping("/listaTarefas")
    public ResponseEntity<List<TarefaListaDTO>> listaTarefas(){
        List<TarefaListaDTO> tarefas = tarefaService.listarTarefas();

        return ResponseEntity.ok(tarefas);
    }

    @PutMapping("tarefa/{id}")
   public ResponseEntity<String> atualizarTarefa(@PathVariable Long id, @RequestBody TarefaDTO tarefaDTO){
        try {
            tarefaService.atualizarTarefa(id, tarefaDTO);
            return  ResponseEntity.ok("Tarefa atualizada!!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }




}