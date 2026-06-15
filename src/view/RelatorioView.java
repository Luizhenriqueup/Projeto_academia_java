package view;

import controller.RelatorioController;
import model.Aluno;
import model.RegistroAcesso;
import utils.ValidacaoUtil;

import java.util.List;
import java.util.Scanner;

public class RelatorioView {

    private Scanner scanner;
    private RelatorioController relatorioController;

    public RelatorioView(Scanner scanner) {
        this.scanner = scanner;
        this.relatorioController = new RelatorioController();
    }

    public void exibirMenu() {
        int opcao = 0;

        do {
            System.out.println("\n=== RELATORIOS ===");
            System.out.println("1 - Alunos Ativos");
            System.out.println("2 - Alunos Vencidos");
            System.out.println("3 - Quantidade de Alunos por Plano");
            System.out.println("4 - Historico de Entradas e Saidas");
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
                    exibirAlunosAtivos();
                    break;
                case 2:
                    exibirAlunosVencidos();
                    break;
                case 3:
                    exibirQuantidadePorPlano();
                    break;
                case 4:
                    exibirHistoricoAcessos();
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private void exibirAlunosAtivos() {
        System.out.println("\n=== ALUNOS ATIVOS ===");
        List<Aluno> ativos = relatorioController.listarAlunosAtivos();

        if (ativos.isEmpty()) {
            System.out.println("Nenhum aluno ativo.");
            return;
        }

        for (Aluno aluno : ativos) {
            System.out.println(aluno.toString());
        }
    }

    private void exibirAlunosVencidos() {
        System.out.println("\n=== ALUNOS VENCIDOS ===");
        List<Aluno> vencidos = relatorioController.listarAlunosVencidos();

        if (vencidos.isEmpty()) {
            System.out.println("Nenhum aluno vencido.");
            return;
        }

        for (Aluno aluno : vencidos) {
            System.out.println(aluno.toString());
        }
    }

    private void exibirQuantidadePorPlano() {
        System.out.println("\n=== QUANTIDADE DE ALUNOS POR PLANO ===");
        System.out.println("BASICO: " + relatorioController.contarPorPlano("BASICO"));
        System.out.println("PREMIUM: " + relatorioController.contarPorPlano("PREMIUM"));
        System.out.println("VIP: " + relatorioController.contarPorPlano("VIP"));
    }

    private void exibirHistoricoAcessos() {
        System.out.println("\n=== HISTORICO DE ENTRADAS E SAIDAS ===");
        List<RegistroAcesso> historico = relatorioController.historicoAcessos();

        if (historico.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }

        for (RegistroAcesso registro : historico) {
            System.out.println(registro.toString());
        }
    }
}