package main.java.com.hilquias.todolist;

import main.java.com.hilquias.todolist.domain.TaskManager;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();

        while(true) {
            taskManager.display();
            System.out.println("| 1 - ADICIONAR TAREFA NA LISTA | " + "2 - EXCLUIR ALGUMA TAREFA | " +
                    "3 - CONCLUIR TAREFA | " + "4 - ARQUIVAR TAREFAS CONLCUIDAS | " +
                    "0 - SAIR |");
            System.out.print("Escolha uma das opções: ");

            byte op = scanner.nextByte();
            switch (op) {
                case 0 -> {
                    scanner.close();
                    System.exit(0);
                }
                case 1 -> taskManager.add();
                case 2 -> taskManager.remove();
                case 3 -> taskManager.complete();
                case 4 -> taskManager.archiveTask();
                default -> System.out.println("Opção inválida.");


            }
        }
    }
}
