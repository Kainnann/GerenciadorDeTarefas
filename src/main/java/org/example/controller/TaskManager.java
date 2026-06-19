package org.example.controller;

import org.example.model.Tarefa;
import org.example.model.TarefaPrioritaria;

import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Tarefa> tarefas;

    public TaskManager(){
        tarefas = new ArrayList<>();
    }

    //adicionar tarefa

    public void adcionarTarefa(Tarefa tarefa){

        tarefas.add(tarefa);

        System.out.println("Nova Tarefa Adicionada!");
    }

    //listar tarefas

    public void listarTarefas(){
        if(tarefas.isEmpty()){
            System.out.println("Nenhuma Tarefa Cadastrada!");
            return;
        }else{
            for(Tarefa tarefa : tarefas){

                System.out.println("Id: " + tarefa.getId());
                System.out.println("Titulo: " + tarefa.getTitulo());
                System.out.println("Descricao: " + tarefa.getDescricao());

                if(tarefa instanceof TarefaPrioritaria){

                    TarefaPrioritaria tp =
                            (TarefaPrioritaria) tarefa;

                    System.out.println(
                            "Prioridade: "
                                    + tp.getPrioridade()
                    );
                }

                if(tarefa.isConcluida()){
                    System.out.println("Status: Concluída");
                }else{
                    System.out.println("Status: Pendente");
                }

                System.out.println("--------------------");
            }
        }
    }

    //status tarefa

    public void concluirTarefa(int id){
        boolean encontrada = false;

        for(Tarefa tarefa : tarefas){
            if(tarefa.getId() == id){
                tarefa.setConcluida(true);

                encontrada = true;
                System.out.println("Tarefa Concluída!");
                break;
            }
        }
        if(!encontrada){
            System.out.println("Tarefa Não Encontrada!");
        }
    }

    //remover tarefa

    public void removerTarefa(int id){

        Tarefa tarefaRemover = null;

        for(Tarefa tarefa : tarefas){
            if(tarefa.getId() == id){
                tarefaRemover = tarefa;
                break;

            }
        }
        if(tarefaRemover != null){
            tarefas.remove(tarefaRemover);
            System.out.println("Tarefa Removida!");
        }else{
            System.out.println("Tarefa Não Encontrada");
        }
    }

}
