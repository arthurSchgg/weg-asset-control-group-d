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
        System.out.println("Olá! Bem-vindo ao SiMoGAI WEG!");
        System.out.println("------------------------------");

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

    public void menuSupervisor() {
        System.out.println("╔═════════════════════════════╗");
        System.out.println("║       Menu Supervisor       ║");
        System.out.println("╠═════════════════════════════╣");
        System.out.println("║                             ║");
        System.out.println("║                             ║");
        System.out.println("║                             ║");
        System.out.println("╚═════════════════════════════╝");
    }

    public void menuTecnico() {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║        Menu Técnico        ║");
        System.out.println("╠════════════════════════════╣");
        System.out.println("║                            ║");
        System.out.println("║                            ║");
        System.out.println("║                            ║");
        System.out.println("╚════════════════════════════╝");
    }

    public void menuOperador() {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║        Menu Técnico        ║");
        System.out.println("╠════════════════════════════╣");
        System.out.println("║                            ║");
        System.out.println("║                            ║");
        System.out.println("║                            ║");
        System.out.println("╚════════════════════════════╝");
    }

    // O method abaixo será implementado futuramente nos menus como uma opção em comum para logout
    // Dentro dos menus, só colocar um switch case e na opção de logout colocar realizarLogout();

    public void realizarLogout() {
        System.out.println("Você saiu da sua conta!\n\n");
        //method processarLogout(); em desenvolvimento...
    }

}
