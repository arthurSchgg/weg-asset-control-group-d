package view;

import controller.SetorController;
import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.Setor;
import model.enums.StatusSetor;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SetorView {

    private final SetorController setorController;
    private final Scanner scanner;

    public SetorView(SetorController setorController) {
        this.setorController = setorController;
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- GESTÃO DE SETORES ---");
            System.out.println("1. Cadastrar Setor");
            System.out.println("2. Listar Todos");
            System.out.println("3. Buscar Setor por ID");
            System.out.println("4. Editar Setor");
            System.out.println("5. Inativar Setor");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consome a quebra de linha do buffer

                switch (opcao) {
                    case 1:
                        telaCadastrar();
                        break;
                    case 2:
                        telaListarTodos();
                        break;
                    case 3:
                        telaBuscarPorId();
                        break;
                    case 4:
                        telaEditar();
                        break;
                    case 5:
                        telaInativar();
                        break;
                    case 0:
                        System.out.println("Saindo do menu de setores...");
                        break;
                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite um número válido.");
                scanner.nextLine(); // Limpa o buffer do scanner para evitar loop infinito
            }
        }
    }

    private void telaCadastrar() {
        System.out.println("\n-- CADASTRO DE NOVO SETOR --");
        try {
            System.out.print("Nome do Setor: ");
            String nome = scanner.nextLine();

            System.out.print("Localização (ex: Galpão 1, Andar 3): ");
            String localizacao = scanner.nextLine();

            System.out.print("Função Principal: ");
            String funcao = scanner.nextLine();

            System.out.print("Descrição: ");
            String descricao = scanner.nextLine();

            // Tenta cadastrar chamando a Controller
            setorController.cadastrarSetor(nome, localizacao, funcao, descricao);

            System.out.println("\n[SUCESSO] Setor cadastrado com sucesso!");

        } catch (IllegalArgumentException | EntidadeNaoEncontradaException e) {
            // Captura as regras de negócio barradas pela Service
            System.out.println("\n[ERRO DE VALIDAÇÃO] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[ERRO INESPERADO] Ocorreu um erro ao tentar cadastrar.");
        }
    }

    private void telaListarTodos() {
        System.out.println("\n-- LISTA DE SETORES --");
        HashMap<Integer, Setor> setores = setorController.listarTodos();

        if (setores.isEmpty()) {
            System.out.println("Nenhum setor cadastrado no momento.");
        } else {
            for (Setor setor : setores.values()) {
                // A formatação da impressão é responsabilidade da View
                // Assumindo que Setor possui getId(), getNome(), getLocalizacao() e getStatusSetor()
                System.out.printf("ID: %d | Nome: %s | Localização: %s | Status: %s\n",
                        setor.getId(),
                        setor.getNome(),
                        setor.getLocalizacao(),
                        setor.getStatus());
            }
        }
    }

    private void telaBuscarPorId() {
        System.out.print("\nDigite o ID do setor que deseja buscar: ");
        try {
            int id = scanner.nextInt();
            scanner.nextLine();

            Setor setor = setorController.buscarPorId(id);
            System.out.println("\n-- SETOR ENCONTRADO --");
            System.out.println(setor.toString());

        } catch (InputMismatchException e) {
            System.out.println("\n[ERRO] O ID deve ser um número inteiro.");
            scanner.nextLine();
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("\n[ERRO] " + e.getMessage());
        }
    }

    private void telaEditar() {
        System.out.println("\n-- EDITAR SETOR --");
        System.out.print("Digite o ID do setor que deseja editar: ");

        try {
            int id = scanner.nextInt();
            scanner.nextLine(); // Consome a quebra de linha

            // Busca o setor primeiro para garantir que existe e mostrar ao usuário qual ele está editando
            Setor setorExistente = setorController.buscarPorId(id);
            System.out.println("Editando o setor: " + setorExistente.getNome() + " (Localização: " + setorExistente.getLocalizacao() + ")");
            System.out.println("Dica: Deixe em branco se quiser manter o valor atual.\n");

            System.out.print("Novo Nome: ");
            String nome = scanner.nextLine();
            if (nome.isBlank()) nome = null;

            System.out.print("Nova Localização: ");
            String localizacao = scanner.nextLine();
            if (localizacao.isBlank()) localizacao = null;

            System.out.print("Nova Função: ");
            String funcao = scanner.nextLine();
            if (funcao.isBlank()) funcao = null;

            System.out.print("Nova Descrição: ");
            String descricao = scanner.nextLine();
            if (descricao.isBlank()) descricao = null;

            // Mantendo a lógica da AtivoView: enviamos null para manter o status atual.
            // A Service deve estar preparada para ignorar campos nulos na hora do update.
            StatusSetor novoStatus = null;

            setorController.editarSetor(id, nome, localizacao, funcao, descricao, novoStatus);
            System.out.println("\n[SUCESSO] Setor atualizado com sucesso!");

        } catch (InputMismatchException e) {
            System.out.println("\n[ERRO] Entrada inválida. Esperava-se um número para o ID.");
            scanner.nextLine();
        } catch (IllegalArgumentException | EntidadeNaoEncontradaException e) {
            System.out.println("\n[ERRO DE VALIDAÇÃO] " + e.getMessage());
        }
    }

    private void telaInativar() {
        System.out.print("\nDigite o ID do setor que deseja inativar: ");
        try {
            int id = scanner.nextInt();
            scanner.nextLine();

            setorController.inativarSetor(id);
            System.out.println("\n[SUCESSO] O setor foi inativado!");

        } catch (InputMismatchException e) {
            System.out.println("\n[ERRO] O ID deve ser um número inteiro.");
            scanner.nextLine();
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("\n[ERRO] " + e.getMessage());
        }
    }
}