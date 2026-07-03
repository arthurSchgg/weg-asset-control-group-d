package view;

import controller.UsuarioController;
import exception.ValorInvalidoException;
import exception.auth.AcessoNegadoException;
import model.entity.Usuario;
import exception.entity.comum.EntidadeNaoEncontradaException;
import model.enums.PerfilAcesso;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class UsuarioView {
    private final Scanner scanner;
    private final UsuarioController controller;

    public UsuarioView(Scanner scanner, UsuarioController controller) {
        this.scanner = scanner;
        this.controller = controller;
    }

    public void exibirMenu() {
        int opcao = -1;
        do {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║        GERENCIAMENTO DE USUÁRIOS     ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║ 1. Cadastrar Usuário                 ║");
            System.out.println("║ 2. Listar Todos os Usuários          ║");
            System.out.println("║ 3. Buscar Usuário por ID             ║");
            System.out.println("║ 4. Buscar Usuário por Login          ║");
            System.out.println("║ 5. Editar Usuário                    ║");
            System.out.println("║ 6. Inativar Usuário                  ║");
            System.out.println("║ 0. Voltar ao Menu Anterior           ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Escolha uma opção: ");

            opcao = lerOpcaoInteira();

            switch (opcao) {
                case 1: cadastrar(); break;
                case 2: listar(); break;
                case 3: buscarPorId(); break;
                case 4: buscarPorLogin(); break;
                case 5: editar(); break;
                case 6: inativar(); break;
                case 0: System.out.println("Voltando..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.println("\n--- NOVO USUÁRIO ---");

        boolean cadastroConcluido = false;

        while(!cadastroConcluido) {
            try {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Login: ");
                String login = scanner.nextLine();
                System.out.print("Senha: ");
                String senha = scanner.nextLine();
                boolean ativo = true;
                System.out.print("Digite o perfil de acesso (ADMINISTRADOR, SUPERVISOR, OPERADOR, TECNICO): ");
                String input = scanner.nextLine().toUpperCase();
                PerfilAcesso perfilAcesso = PerfilAcesso.valueOf(input);

                String resultado = controller.Cadastrar(nome, login, senha, ativo, perfilAcesso);
                System.out.println("=> " + resultado);

                cadastroConcluido = true;

            } catch(IllegalArgumentException e) {
                System.out.println("Perfil de acesso inválido. Tente novamente.");
            } catch (RuntimeException e) {
                System.out.println("\n[!] Erro de validação: " + e.getMessage());
                System.out.println("Tente cadastrar novamente.\n");
            }
        }
    }

    private void listar() {
        System.out.println("\n--- LISTA DE USUÁRIOS ---");
        List<Usuario> usuarios = controller.ListarUsuarios();
        if (usuarios == null || usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        for (Usuario u : usuarios) {
            exibirDetalhesUsuario(u);
        }
    }

    private void buscarPorId() {
        System.out.println("\n--- BUSCAR USUÁRIO POR ID ---");
        System.out.print("Digite o ID do usuário: ");
        int id = lerOpcaoInteira();

        if (id == -1) {
            System.out.println("Operação cancelada. ID inválido.");
            return;
        }

        System.out.println("\n[Processando] Buscando usuário...");
        try {
            Usuario usuario = controller.BuscarPorId(id);
            exibirDetalhesUsuario(usuario);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("=> Erro: " + e.getMessage());
        }
    }

    private void buscarPorLogin() {
        System.out.println("\n--- BUSCAR USUÁRIO POR LOGIN ---");
        System.out.print("Digite o login do usuário: ");
        String login = scanner.nextLine().trim();

        if (login.isEmpty()) {
            System.out.println("Operação cancelada. O login não pode ser vazio.");
            return;
        }

        System.out.println("\n[Processando] Buscando usuário...");
        try {
            Usuario usuario = controller.BuscarPorLogin(login);
            exibirDetalhesUsuario(usuario);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("=> Erro: " + e.getMessage());
        }
    }

    private void exibirDetalhesUsuario(Usuario usuario) {
        System.out.println("========================================");
        System.out.println("Nome    : " + usuario.getNome());
        System.out.println("Login   : " + usuario.getLogin());
        System.out.println("Perfil  : " + usuario.getPerfilAcesso());
        System.out.println("Status  : " + (usuario.isAtivo() ? "Ativo" : "Inativo"));
        System.out.println("========================================");
    }

    private void editar() {
        System.out.println("\n--- EDITAR USUÁRIO ---");
        System.out.print("Digite o login do usuário que deseja editar: ");
        String loginOriginal = scanner.nextLine().trim();

        try {
            Usuario existente = controller.BuscarPorLogin(loginOriginal);

            System.out.print("Novo Nome [" + existente.getNome() + "] (Pressione Enter para manter): ");
            String novoNome = scanner.nextLine().trim();
            if (!novoNome.isEmpty()) {
                existente.setNome(novoNome);
            }

            System.out.print("Nova Senha (Pressione Enter para manter): ");
            String novaSenha = scanner.nextLine().trim();
            if (!novaSenha.isEmpty()) {
                existente.setSenha(novaSenha);
            }

            System.out.print("Novo Perfil [" + existente.getPerfilAcesso() + "] (ADMINISTRADOR, SUPERVISOR, OPERADOR, TECNICO ou Enter para manter): ");
            String inputPerfil = scanner.nextLine().trim().toUpperCase();
            if (!inputPerfil.isEmpty()) {
                try {
                    PerfilAcesso novoPerfil = PerfilAcesso.valueOf(inputPerfil);
                    existente.setPerfilAcesso(novoPerfil);
                } catch (IllegalArgumentException e) {
                    System.out.println("\n[AVISO] Perfil '" + inputPerfil + "' inválido. Mantendo o perfil anterior.");
                }
            }

            System.out.println("\n[Processando] Atualizando dados...");

            Usuario resultado = controller.EditarUsuario(loginOriginal, existente);

            if (resultado != null) {
                System.out.println("=> Usuário editado com sucesso!");
            } else {
                System.out.println("=> Erro: Não foi possível salvar as alterações.");
            }

        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("=> Erro: " + e.getMessage());
        }
    }

    private void inativar() {
        System.out.println("\n--- INATIVAR USUÁRIO ---");
        System.out.print("Digite o login do usuário a ser inativado: ");
        String login = scanner.nextLine();

        try {
            Usuario usuario = controller.BuscarPorLogin(login);
            String resultado = controller.InativarUsuario(usuario);
            System.out.println("=> " + resultado);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("=> Erro: " + e.getMessage());
        }
    }

    private int lerOpcaoInteira() {
        try {
            int valor = scanner.nextInt();
            scanner.nextLine();
            return valor;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }
}