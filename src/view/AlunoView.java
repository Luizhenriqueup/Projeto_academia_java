package view;

import controller.AlunoController;
import model.Aluno;
import utils.ValidacaoUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class AlunoView {

    private Scanner scanner;
    private AlunoController alunoController;

    public AlunoView(Scanner scanner) {
        this.scanner = scanner;
        this.alunoController = new AlunoController();
    }

    public void exibirMenu() {
        int opcao = 0;

        do {
            System.out.println("\n=== GERENCIAR ALUNOS ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Listar Alunos");
            System.out.println("3 - Remover Aluno");
            System.out.println("4 - Renovar Plano");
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
                    cadastrarAluno();
                    break;
                case 2:
                    listarAlunos();
                    break;
                case 3:
                    removerAluno();
                    break;
                case 4:
                    renovarPlano();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void cadastrarAluno() {
        System.out.println("\n=== CADASTRAR ALUNO ===");

        String nome;
        do {
            System.out.print("Nome: ");
            nome = scanner.nextLine();
            if (!ValidacaoUtil.nomeValido(nome)) {
                System.out.println("Nome invalido. Tente novamente.");
            }
        } while (!ValidacaoUtil.nomeValido(nome));

        String cpf;
        while (true) {
            System.out.print("CPF (somente numeros, 11 digitos): ");
             cpf = scanner.nextLine();

            if (!ValidacaoUtil.cpfValido(cpf)) {
        System.out.println("CPF invalido. Digite 11 numeros.");
        continue;
            }

             if (alunoController.buscarPorCpf(cpf) != null) {
        System.out.println("CPF ja cadastrado! Digite outro CPF.");
        continue;
         }

    break;
}

        int idade;
        while (true) {
            System.out.print("Idade: ");
            String entradaIdade = scanner.nextLine();
            if (ValidacaoUtil.numeroInteiroValido(entradaIdade)) {
                idade = Integer.parseInt(entradaIdade);
                break;
            }
            System.out.println("Idade invalida. Digite um numero.");
        }

        String plano;
        do {
            System.out.println("Planos disponiveis: BASICO, PREMIUM, VIP");
            System.out.print("Escolha o plano: ");
            plano = scanner.nextLine();
            if (!ValidacaoUtil.planoValido(plano)) {
                System.out.println("Plano invalido. Escolha BASICO, PREMIUM ou VIP.");
            }
        } while (!ValidacaoUtil.planoValido(plano));

        LocalDate dataInicio;
        while (true) {
            System.out.print("Data de inicio do plano (dd/MM/yyyy): ");
            String entradaData = scanner.nextLine();
            if (ValidacaoUtil.dataValida(entradaData)) {
                dataInicio = ValidacaoUtil.converterParaData(entradaData);
                break;
            }
            System.out.println("Data invalida. Use o formato dd/MM/yyyy.");
        }

        alunoController.cadastrarAluno(nome, cpf, idade, plano, dataInicio);
        System.out.println("Aluno cadastrado com sucesso!");
        System.out.println("Vencimento do plano: " + dataInicio.plusDays(30).format(
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }

    private void listarAlunos() {
        System.out.println("\n=== LISTA DE ALUNOS ===");
        List<Aluno> alunos = alunoController.listarAlunos();

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (Aluno aluno : alunos) {
            System.out.println(aluno.toString());
        }
    }

    private void removerAluno() {
        System.out.println("\n=== REMOVER ALUNO ===");
        System.out.print("Digite o ID do aluno: ");
        String entrada = scanner.nextLine();

        if (!ValidacaoUtil.numeroInteiroValido(entrada)) {
            System.out.println("ID invalido.");
            return;
        }

        int id = Integer.parseInt(entrada);

        if (alunoController.removerAluno(id)) {
            System.out.println("Aluno removido com sucesso!");
        } else {
            System.out.println("Aluno nao encontrado.");
        }
    }

    private void renovarPlano() {
        System.out.println("\n=== RENOVAR PLANO ===");
        System.out.print("Digite o ID do aluno: ");
        String entrada = scanner.nextLine();

        if (!ValidacaoUtil.numeroInteiroValido(entrada)) {
            System.out.println("ID invalido.");
            return;
        }

        int id = Integer.parseInt(entrada);

        if (alunoController.renovarPlano(id)) {
            System.out.println("Plano renovado com sucesso! Novo vencimento em 30 dias a partir de hoje.");
        } else {
            System.out.println("Aluno nao encontrado.");
        }
    }
}