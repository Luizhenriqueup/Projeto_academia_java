package view;

import controller.AlunoController;
import controller.RegistroAcessoController;
import model.Aluno;
import utils.ValidacaoUtil;

import java.util.Scanner;

public class RegistroAcessoView {

    private Scanner scanner;
    private AlunoController alunoController;
    private RegistroAcessoController registroController;

    public RegistroAcessoView(Scanner scanner) {
        this.scanner = scanner;
        this.alunoController = new AlunoController();
        this.registroController = new RegistroAcessoController();
    }

    public void exibirMenu() {
        int opcao = 0;

        do {
            System.out.println("\n=== REGISTRAR ENTRADA/SAIDA ===");
            System.out.println("1 - Registrar Entrada");
            System.out.println("2 - Registrar Saida");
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
                    registrarEntrada();
                    break;
                case 2:
                    registrarSaida();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void registrarEntrada() {
        System.out.println("\n=== REGISTRAR ENTRADA ===");
        System.out.print("Digite o ID do aluno: ");
        String entradaId = scanner.nextLine();

        if (!ValidacaoUtil.numeroInteiroValido(entradaId)) {
            System.out.println("ID invalido.");
            return;
        }

        int id = Integer.parseInt(entradaId);
        Aluno aluno = alunoController.buscarPorId(id);

        if (aluno == null) {
            System.out.println("Aluno nao encontrado.");
            return;
        }

        if (registroController.alunoEstaDentro(id)) {
            System.out.println("Este aluno ja esta na academia. Registre a saida primeiro.");
            return;
        }

        registroController.registrarEntrada(id, aluno.getNome());
        System.out.println("Entrada registrada com sucesso para " + aluno.getNome() + "!");
    }

    private void registrarSaida() {
        System.out.println("\n=== REGISTRAR SAIDA ===");
        System.out.print("Digite o ID do aluno: ");
        String entradaId = scanner.nextLine();

        if (!ValidacaoUtil.numeroInteiroValido(entradaId)) {
            System.out.println("ID invalido.");
            return;
        }

        int id = Integer.parseInt(entradaId);
        Aluno aluno = alunoController.buscarPorId(id);

        if (aluno == null) {
            System.out.println("Aluno nao encontrado.");
            return;
        }

        if (registroController.registrarSaida(id)) {
            System.out.println("Saida registrada com sucesso para " + aluno.getNome() + "!");
        } else {
            System.out.println("Este aluno nao possui entrada registrada sem saida.");
        }
    }
}