package view;

import controller.LoginController;

import java.util.Scanner;

public class LoginView {

    private Scanner scanner;
    private LoginController loginController;

    public LoginView(Scanner scanner) {
        this.scanner = scanner;
        this.loginController = new LoginController();
    }

    public boolean iniciar() {
        if (!loginController.existeUsuarioCadastrado()) {
            cadastrarPrimeiroUsuario();
        }

        return realizarLogin();
    }

    private void cadastrarPrimeiroUsuario() {
        System.out.println("=== CADASTRO DO PRIMEIRO USUARIO ===");
        System.out.println("Nenhum usuario cadastrado. Realize o cadastro inicial.");

        System.out.print("Digite o login: ");
        String login = scanner.nextLine();

        System.out.print("Digite a senha: ");
        String senha = scanner.nextLine();

        loginController.cadastrarUsuario(login, senha);
        System.out.println("Usuario cadastrado com sucesso!");
    }

    private boolean realizarLogin() {
        int tentativas = 0;

        while (tentativas < 3) {
            System.out.println("=== LOGIN ===");
            System.out.print("Login: ");
            String login = scanner.nextLine();

            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            if (loginController.validarLogin(login, senha)) {
                System.out.println("Login realizado com sucesso!");
                return true;
            }

            tentativas++;
            System.out.println("Login ou senha incorretos. Tentativas restantes: " + (3 - tentativas));
        }

        System.out.println("Voce excedeu o numero de tentativas.");
        return solicitarNovaSenha();
    }

    private boolean solicitarNovaSenha() {
        System.out.println("=== REDEFINICAO DE SENHA ===");

        while (true) {
            System.out.print("Digite uma nova senha: ");
            String novaSenha = scanner.nextLine();

            if (loginController.senhaUsadaAnteriormente(novaSenha)) {
                System.out.println("Essa senha ja foi utilizada anteriormente. Escolha outra.");
                continue;
            }

            loginController.alterarSenha(novaSenha);
            System.out.println("Senha alterada com sucesso! Faca login novamente.");
            return realizarLogin();
        }
    }
}