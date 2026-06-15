package view;

import controller.AlunoController;
import utils.ValidacaoUtil;

import java.util.Scanner;

public class PlanoView {

    private Scanner scanner;
    private AlunoController alunoController;

    public PlanoView(Scanner scanner) {
        this.scanner = scanner;
        this.alunoController = new AlunoController();
    }

    public void exibirMenu() {
        int opcao = 0;

        do {
            System.out.println("\n=== GERENCIAR PLANOS ===");
            System.out.println("1 - Ver descricao dos planos");
            System.out.println("2 - Alterar plano de um aluno");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opcao: ");

            String entrada = scanner.nextLine();

            if (!ValidacaoUtil.numeroInteiroValido(entrada)) {
                System.out.println("Opcao invalida!");
                continue;
            }

            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1:
                    verDescricaoPlanos();
                    break;
                case 2:
                    alterarPlanoAluno();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void verDescricaoPlanos() {
        System.out.println("\n=== PLANOS DISPONIVEIS ===");
        System.out.println("BASICO  - Sem personal");
        System.out.println("PREMIUM - Personal 3 vezes por semana");
        System.out.println("VIP     - Personal todos os dias");
    }

    private void alterarPlanoAluno() {
        System.out.println("\n=== ALTERAR PLANO DE ALUNO ===");
        System.out.print("Digite o ID do aluno: ");
        String entradaId = scanner.nextLine();

        if (!ValidacaoUtil.numeroInteiroValido(entradaId)) {
            System.out.println("ID invalido.");
            return;
        }

        int id = Integer.parseInt(entradaId);

        if (alunoController.buscarPorId(id) == null) {
            System.out.println("Aluno nao encontrado.");
            return;
        }

        String novoPlano;
        do {
            System.out.println("Planos disponiveis: BASICO, PREMIUM, VIP");
            System.out.print("Novo plano: ");
            novoPlano = scanner.nextLine();
            if (!ValidacaoUtil.planoValido(novoPlano)) {
                System.out.println("Plano invalido.");
            }
        } while (!ValidacaoUtil.planoValido(novoPlano));

        alunoController.atualizarPlano(id, novoPlano);
        System.out.println("Plano atualizado com sucesso!");
    }
}