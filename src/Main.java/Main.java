import view.LoginView;
import view.MenuPrincipalView;

import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        criarPastaDados();

        Scanner scanner = new Scanner(System.in);

        LoginView loginView = new LoginView(scanner);
        boolean autenticado = loginView.iniciar();

        if (autenticado) {
            MenuPrincipalView menuPrincipal = new MenuPrincipalView(scanner);
            menuPrincipal.exibirMenu();
        }

        scanner.close();
    }

    private static void criarPastaDados() {
        File pasta = new File("dados");
        if (!pasta.exists()) {
            pasta.mkdir();
        }
    }
}