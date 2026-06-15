package view;

import controller.PersonalController;
import model.Personal;
import controller.AlunoController;
import model.Aluno;

import java.util.List;
import java.util.Scanner;

public class PersonalView {

    private Scanner scanner;
    private PersonalController controller;

    public PersonalView(Scanner scanner) {
        this.scanner = scanner;
        this.controller = new PersonalController();
    }

    public void exibirMenu() {

        int opcao;

        do {

            System.out.println("\n=== PERSONAIS ===");
            System.out.println("1 - Listar Personais");
            System.out.println("2 - Vincular Personal");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {

                case 1:
                    listarPersonais();
                    break;
                case 2:
                    vincularPersonal();
                    break;
                case 0:
                    System.out.println("Voltando...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void listarPersonais() {

        List<Personal> lista = controller.listar();

        System.out.println("\n=== PERSONAIS DISPONIVEIS ===");

        for (Personal p : lista) {
            System.out.println(
                    "ID: " + p.getId()
                    + " | Nome: " + p.getNome()
                    + " | Alunos: "
                    + p.getQuantidadeAlunos()
                    + "/5"
            );
        }
    }
    private void vincularPersonal() {

    AlunoController alunoController = new AlunoController();

    System.out.print("Digite o ID do aluno: ");
    int idAluno = Integer.parseInt(scanner.nextLine());

    Aluno aluno = alunoController.buscarPorId(idAluno);

    if (aluno == null) {
        System.out.println("Aluno nao encontrado.");
        return;
    }

    String plano = aluno.getPlano().getNome().toUpperCase();

    if (plano.equals("BASICO")) {
        System.out.println("Plano BASICO nao possui personal.");
        return;
    }

    if (plano.equals("VIP")) {
        System.out.println("Plano VIP ja possui acompanhamento incluso.");
        return;
    }

    listarPersonais();

    System.out.print("Escolha o ID do personal: ");
    int idPersonal = Integer.parseInt(scanner.nextLine());

    boolean sucesso = controller.vincularAluno(aluno, idPersonal);

    if (sucesso) {
        System.out.println("Personal vinculado com sucesso!");
    } else {
        System.out.println("Personal lotado ou inexistente.");
    }
}
}