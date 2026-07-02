package view;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaView {

    private final Scanner scanner;
    private final LoginView loginView;

    public SistemaView(LoginView loginView) {
        this.scanner = new Scanner(System.in);
        this.loginView = loginView;
    }

    public void iniciarSistema() {
        loginView.obterLoginComSenha();
    }

    public void direcionarUsuario(String nivelAcesso) {
        int opcao = -1;

        do {
            switch (nivelAcesso.toUpperCase()) {
                case "ADMINISTRADOR":
                    loginView.menuAdministrador();
                    break;
                case "SUPERVISOR":
                    loginView.menuSupervisor();
                    break;
                case "TECNICO":
                    loginView.menuTecnico();
                    break;
                case "OPERADOR":
                    loginView.menuOperador();
                    break;
                default:
                    System.out.println("Erro: Nível de acesso desconhecido.");
                    encerrarSistema();
                    return;
            }

            System.out.print("Escolha uma opção: ");

            opcao = lerOpcaoInteira();

            switch (opcao) {
                case 1:
                    System.out.println("\n[Processando] Realizando ação do perfil " + nivelAcesso + "...");
                    break;
                case 2:
                    efetuarLogout();
                    return;
                case 3:
                    encerrarSistema();
                    break;
                default:
                    System.out.println("Opção inválida! Selecione uma opção dentre as apresentadas");
            }

        } while (opcao != 3);
    }

    private int lerOpcaoInteira() {
        try {
            int valor = scanner.nextInt();
            scanner.nextLine(); // Limpa o scanner
            return valor;
        } catch (InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Digite apenas números.");
            scanner.nextLine(); // Limpa o input incorreto
            return -1;
        }
    }

    private void efetuarLogout() {
        loginView.realizarLogout();
        iniciarSistema();
    }

    public void encerrarSistema() {
        System.out.println("\nFinalizando processos do SiMoGAI WEG...");
        System.out.println("Sistema encerrado com sucesso. Até logo!");
        scanner.close();
        System.exit(0);
    }
}