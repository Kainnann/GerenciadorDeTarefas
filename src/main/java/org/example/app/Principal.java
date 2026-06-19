package org.example.app;

import org.example.controller.TaskManager;
import org.example.model.Tarefa;
import org.example.model.TarefaPrioritaria;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        TaskManager tarefaa = new TaskManager();

        Scanner ler = new Scanner(System.in);

        int opc;

        while(true){
            System.out.println("----------GERENCIADOR DE TAREFAS-----------");
            System.out.println("1. Criar Nova Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Concluir Tarefa");
            System.out.println("4. Remover Tarefa");
            System.out.println("5. Sair");
            System.out.println("Escolha Uma Opcão: ");

            opc = ler.nextInt();

            switch (opc){
                case 1:
                    System.out.println("Digite o Id Da Tarefa:");
                    int id = ler.nextInt();
                    ler.nextLine();

                    System.out.println("Digite o Título Da Tarefa:");
                    String titulo = ler.nextLine();

                    System.out.println("Digite a Descrição Da Tarefa:");
                    String descricao = ler.nextLine();

                    System.out.println("A tarefa é prioritária?");
                    System.out.println("1 - Sim");
                    System.out.println("2 - Não");

                    int tipo = ler.nextInt();
                    ler.nextLine();

                    Tarefa tarefa;

                    if(tipo == 1){

                        System.out.println("Digite a prioridade:");
                        int prioridade = ler.nextInt();
                        ler.nextLine();

                        tarefa = new TarefaPrioritaria(
                                id,
                                titulo,
                                descricao,
                                prioridade
                        );

                    }else{

                        tarefa = new Tarefa(
                                id,
                                titulo,
                                descricao
                        );
                    }

                    tarefaa.adcionarTarefa(tarefa);

                    break;
                case 2:
                    tarefaa.listarTarefas();
                    break;
                case 3:
                    System.out.println("Digite o Id Da Tarefa Que Deseja Concluir");
                    int idConcluir = ler.nextInt();

                    tarefaa.concluirTarefa(idConcluir);
                    break;
                case 4:
                    System.out.println("Digite o Id Da Tarefa Que Deseja Remover");
                    int idRemove = ler.nextInt();

                    tarefaa.removerTarefa(idRemove);
                    break;
                case 5:
                    System.out.println("Saindo...");
                    ler.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção Inválida.");
            }
        }

    }
}
