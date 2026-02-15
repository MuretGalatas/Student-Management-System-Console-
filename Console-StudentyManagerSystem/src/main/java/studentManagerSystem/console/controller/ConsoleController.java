package studentManagerSystem.console.controller;


import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author muret
 */
public class ConsoleController {

    public static void run()
    {
        try (Scanner sc = new Scanner(System.in))
        {
            menuGeral(sc);
        }catch(Exception e)
        {
            System.out.println("Erro:" + e.getMessage());
            e.getStackTrace();
        }
    }
    
    public static void menuGeral(Scanner sc) {
        int option;
        do {
            System.out.println("\n\n\n");
            System.out.println("=======Painel de Controlo=======");
            System.out.println("");
            System.out.println("Estudantes --------------- [1]");
            System.out.println("Cursos ------------------- [2]");
            System.out.println("Disciplinas -------------- [3]");
            System.out.println("Professores -------------- [4]");
            System.out.println("Avaliacao  --------------- [5]");
            System.out.println("Utilizadores-------------- [6]");
            System.out.println("Voltar -- ---------------- [0]");
            System.out.print("Opcao: ");
            option = validInt(sc);
            switch (option) {
                case 1 -> MenuEstudante(sc);
                case 2 -> System.out.println("~TO~DO");
                case 3 -> System.out.println("~TO~DO");
                case 4 -> System.out.println("~TO~DO");
                case 5 -> System.out.println("~TO~DO");
                case 6 -> System.out.println("~TO~DO");
                default -> {
                    if (option == 0) return;
                    System.out.println("Opcao invalida");
                }
            }

        } while (true);
    }

    public static void MenuEstudante(Scanner sc) {
        int option;
        do {
            System.out.println("\n\n\n");
            System.out.println("=======Painel Esudante=======");
            System.out.println("Cadastrar --------------- [1]");
            System.out.println("Actualizar -------------- [2]");
            System.out.println("Listar ------------------ [3]");
            System.out.println("Pesquisar --------------- [4]");
            System.out.println("Ver Matricula------------ [5]");
            System.out.println("Eliminar  --------------- [6]");
            System.out.println("Voltar -- --------------- [0]");
            System.out.print("Opcao: ");
            option = validInt(sc);
            switch (option) {
                case 1 -> System.out.println("~TO~DO");
                case 2 -> System.out.println("~TO~DO");
                case 3 -> System.out.println("~TO~DO");
                case 4 -> System.out.println("~TO~DO");
                case 5 -> System.out.println("~TO~DO");
                case 6 -> System.out.println("~TO~DO");
                default -> {
                    if (option == 0) return;
                    System.out.println("Opcao invalida");
                }
            }

        } while (true);
    }

    public static int validInt(Scanner sc) {
        int option;
        while (true) {
            try {
                option = sc.nextInt();
                return option;
            } catch (Exception e) {
                System.out.println("Opcao invalida.");
                sc.next();
                System.out.print("Opcao: ");
                return validInt(sc);
            }
        }
    }
}
