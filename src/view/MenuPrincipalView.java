package view;

import utils.ValidacaoUtil;

import java.util.Scanner;

public class MenuPrincipalView {

    private Scanner scanner;
    private AlunoView alunoView;
    private PlanoView planoView;
    private RegistroAcessoView registroAcessoView;
    private RelatorioView relatorioView;

    public MenuPrincipalView(Scanner scanner) {
        this.scanner = scanner;
        this.alunoView = new AlunoView(scanner);
        this.planoView = new PlanoView(scanner);
        this.registroAcessoView = new RegistroAcessoView(scanner);
        this.relatorioView = new RelatorioView(scanner);
    }

    public void exibirMenu() {
        int opcao = 0;

        do {
            System.out.println("\n========================================");
            System.out.println("        SISTEMA DE ACADEMIA");
            System.out.println("========================================");
            System.out.println("1 - Gerenciar Alunos");
            System.out.println("2 - Gerenciar Planos");
            System.out.println("3 - Registrar Entrada/Saida");
            System.out.println("4 - Relatorios");
            System.out.println("5 - Gerenciar Personais");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            String entrada = scanner.nextLine();

            if (!ValidacaoUtil.numeroInteiroValido(entrada)) {
                System.out.println("Opcao invalida!");
                continue;
            }

            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1:
                    alunoView.exibirMenu();
                    break;
                case 2:
                    planoView.exibirMenu();
                    break;
                case 3:
                    registroAcessoView.exibirMenu();
                    break;
                case 4:
                    relatorioView.exibirMenu();
                    break;
                case 5:
                    new PersonalView(scanner).exibirMenu();
                    break;
                case 0:
                    System.out.println("Saindo do sistema. Ate logo!");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }
}