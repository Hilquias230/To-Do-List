package main.java.com.hilquias.todolist.domain;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskManager {
    private final ArrayList<Task> tasks = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void add() {
        System.out.println("=== INCLUA TAREFAS ===");
        while (true) {
            System.out.print("Digite aqui (P para parar): ");
            String description = scanner.nextLine();
            if (description.equalsIgnoreCase("p")) {
                break;
            }

            tasks.add(new Task(description));
        }
    }

    public void remove() {
        if (tasks.isEmpty()) {
            System.out.println("Não há tarefa na lista");
        } else {
            System.out.print("Qual tarefa planeja excluir?:  ");
            byte del = scanner.nextByte();
            try {
                tasks.remove(del - 1);
            } catch (Exception e) {
                System.out.println("Número inválido");
            }
        }
    }

    public void complete() {
        if (tasks.isEmpty()) {
            System.out.println("Não há tarefa na lista");
        }
        System.out.print("Qual tarefa você concluiu?:  ");
        int num = scanner.nextInt();
        scanner.nextLine();

        if (num < 1 || num > tasks.size()) {
            System.out.println("Número inválido");
        }

        Task t = tasks.get(num - 1);

        if (t.isComplete()) {
            System.out.println("Está tarefa já está concluida");

        } else {
            t.completed();
            System.out.println("Tarefa conluída: " + t.getDescription());
        }
    }

    public void archiveTask() {
        List<Task> complete = tasks.stream().filter(Task::isComplete).toList();

        if (complete.isEmpty()) {
            System.out.println("Não há tarefas concluidas");
        }

        System.out.print("Você deseja arquivar as tarefas concluídas em um txt?[S/N]: ");
        String res = scanner.nextLine().trim();

        if (!res.equalsIgnoreCase("s")) {
            return;
        } else  {
            File file = new File("tarefas-concluidas.txt");
            try(FileWriter fw = new FileWriter(file, true)) {
                for (Task t : complete) {
                    fw.write("- "+ t.getDescription() + System.lineSeparator());
                    System.out.println("Feito com sucesso! Termine o programa para ver o arquivo ");
                }
            } catch (IOException e) {
                System.out.println("Erro ao salvar o arqivo: " + e.getMessage());
            }
        }
    }

    public void display() {
        System.out.println();
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║           TAREFAS            ║");
        System.out.println("╚══════════════════════════════╝");

        if (tasks.isEmpty()) {
            System.out.println("  Nenhuma tarefa cadastrada.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                String mark = t.isComplete() ? "[x]" : "[ ]";
                System.out.printf("  %d. %s %s%n", i + 1, mark,t.getDescription());
            }
        }
        System.out.println();
    }
}
