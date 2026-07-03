package view;

import controller.UsuarioController;
import model.entity.Usuario;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaView {

    private final UsuarioView usuarioView;
    private final Scanner scanner;
    private final LoginView loginView;

    public SistemaView(LoginView loginView, UsuarioController usuarioController) {
        this.scanner = new Scanner(System.in);
        this.loginView = loginView;
        this.usuarioView = new UsuarioView(this.scanner, usuarioController);
    }

    public Usuario iniciarSistema() {
        Usuario usuario = loginView.obterLoginComSenha();
        return usuario;
    }

    public void direcionarUsuario(String nivelAcesso) {

        switch (nivelAcesso.toUpperCase()) {
            case "ADMINISTRADOR":
                fluxoAdministrador();
                break;
                //todo arrumar os cases SUPERVISOR, TECNICO E OPERADOR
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

    }

    private void fluxoAdministrador() {
        int opcao = -1;
        do {
            loginView.menuAdministrador();

            opcao = lerOpcaoInteira();

            switch (opcao) {
                case 1:
                    usuarioView.exibirMenu();
                    break;
                case 2:
                    System.out.println("\n[Ação] Abrindo módulo de Ativos...");
                    break;
                case 3:
                    System.out.println("\n[Ação] Gerando Relatórios completos...");
                    break;
                case 4:
                    efetuarLogout();
                    return;
                case 5:
                    encerrarSistema();
                    return;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (true);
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

        Usuario novoUsuarioLogado = null;

        while (novoUsuarioLogado == null) {
            novoUsuarioLogado = iniciarSistema();
            if(novoUsuarioLogado == null) {
                System.out.println("\n[!] Tente novamente.\n");
            }
        }

        direcionarUsuario(novoUsuarioLogado.getPerfilAcesso().toString());
    }

    public void encerrarSistema() {
        System.out.println("\nFinalizando processos do SiMoGAI WEG...");
        System.out.println("Sistema encerrado com sucesso. Até logo!");
        scanner.close();
        System.exit(0);
    }
}