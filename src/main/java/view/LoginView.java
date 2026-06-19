package view;

import java.util.Scanner;
import controller.AuthController;

public class LoginView {
    Scanner leia;
    AuthController authController; // Referência do controller

    // Conecta controller com a view
    public void setAuthController(AuthController authController) {
        this.authController = authController;
    }

    public LoginView() {
        leia = new Scanner(System.in);
    }

    public void obterLoginComSenha() {
        System.out.print("Digite seu nome de usuário: ");
        String usuario = leia.nextLine();

        System.out.println("Digite sua senha: ");
        String senha = leia.nextLine();

        controller.autenticar(usuario, senha);
    }

    public void menuAdministrador() {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║     Menu Administrador     ║");
        System.out.println("╠════════════════════════════╣");
        System.out.println("║                            ║");
        System.out.println("║                            ║");
        System.out.println("║                            ║");
        System.out.println("╚════════════════════════════╝");
    }



}
