package view;

import java.util.Scanner;
import controller.AuthController;
import model.entity.Usuario;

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

    public Usuario obterLoginComSenha() {
        System.out.println("Olá! Bem-vindo ao SiMoGAI WEG!");
        System.out.println("------------------------------");

        System.out.print("Digite seu nome de usuário: ");
        String usuario = leia.nextLine();

        System.out.print("Digite sua senha: ");
        String senha = leia.nextLine();

        Usuario usuarioAutenticado = authController.Login(usuario, senha);
        return usuarioAutenticado;
    }

    // TODO arrumar funções para corresponder com o sistema
    public void menuAdministrador() {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║     Menu Administrador     ║");
        System.out.println("╠════════════════════════════╣");
        System.out.println("║ 1. Gerenciar usuários      ║");
        System.out.println("║ 2. Gerenciar ativos  (WIP) ║");
        System.out.println("║ 3. Gerenciar setores (WIP) ║");
        System.out.println("║ 4. Fazer Logout (Logoff)   ║");
        System.out.println("║ 5. Encerrar o Sistema      ║");
        System.out.println("╚════════════════════════════╝");
        System.out.print("Escolha uma opção: ");
    }

    public void menuSupervisor() {
        System.out.println("╔═════════════════════════════╗");
        System.out.println("║       Menu Supervisor       ║");
        System.out.println("╠═════════════════════════════╣");
        System.out.println("║ 1.                          ║");
        System.out.println("║ 2.                          ║");
        System.out.println("║ 3.                          ║");
        System.out.println("║ 4. Fazer Logout (Logoff)    ║");
        System.out.println("║ 5. Encerrar o Sistema       ║");
        System.out.println("╚═════════════════════════════╝");
        System.out.print("Escolha uma opção: ");
    }

    public void menuTecnico() {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║        Menu Técnico        ║");
        System.out.println("╠════════════════════════════╣");
        System.out.println("║ 1.                         ║");
        System.out.println("║ 2.                         ║");
        System.out.println("║ 3.                         ║");
        System.out.println("║ 4. Fazer Logout (Logoff)   ║");
        System.out.println("║ 5. Encerrar o Sistema      ║");
        System.out.println("╚════════════════════════════╝");
        System.out.print("Escolha uma opção: ");
    }

    public void menuOperador() {
        System.out.println("╔═════════════════════════════╗");
        System.out.println("║        Menu Operador        ║");
        System.out.println("╠═════════════════════════════╣");
        System.out.println("║ 1.                          ║");
        System.out.println("║ 2.                          ║");
        System.out.println("║ 3.                          ║");
        System.out.println("║ 4. Fazer Logout (Logoff)    ║");
        System.out.println("║ 5. Encerrar o Sistema       ║");
        System.out.println("╚═════════════════════════════╝");
        System.out.print("Escolha uma opção: ");
    }

    // O method abaixo será implementado futuramente nos menus como uma opção em comum para logout
    // Dentro dos menus, só colocar um switch case e na opção de logout colocar realizarLogout();

    public void realizarLogout() {
        System.out.println("Você saiu da sua conta!\n\n");
        //method processarLogout(); em desenvolvimento...
    }

}
