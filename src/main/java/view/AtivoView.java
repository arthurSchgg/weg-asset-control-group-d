package view;

import controller.AtivoController;
import exception.EntidadeNaoEncontradaException;
import model.entity.AtivoIndustrial;
import model.entity.Setor;
import model.enums.StatusAtivo;
import model.enums.StatusSetor;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AtivoView {

    private final AtivoController ativoController;
    private final Scanner scanner;

    public AtivoView(AtivoController ativoController) {
        this.ativoController = ativoController;
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- GESTÃO DE ATIVOS INDUSTRIAIS ---");
            System.out.println("1. Cadastrar Ativo");
            System.out.println("2. Listar Todos");
            System.out.println("3. Buscar Ativo por ID");
            System.out.println("4. Editar Ativo");
            System.out.println("5. Inativar Ativo");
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
                        System.out.println("Saindo do menu de ativos...");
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
        System.out.println("\n-- CADASTRO DE NOVO ATIVO --");
        try {
            System.out.print("Código Patrimonial: ");
            int codigo = scanner.nextInt();
            scanner.nextLine(); // Consome o buffer

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Tipo: ");
            String tipo = scanner.nextLine();

            System.out.print("Fabricante: ");
            String fabricante = scanner.nextLine();

            System.out.print("Modelo: ");
            String modelo = scanner.nextLine();

            // Aqui você chamaria a sua lógica/controller de Setor para o usuário escolher um setor real.
            // Para o código compilar e fazer sentido, estou usando um método simulado abaixo.
            Setor setor = escolherSetor();

            // Tenta cadastrar chamando a Controller
            ativoController.cadastrarAtivo(codigo, nome, tipo, fabricante, modelo, setor);

            System.out.println("\n[SUCESSO] Ativo cadastrado com sucesso!");

        } catch (InputMismatchException e) {
            System.out.println("\n[ERRO] Entrada inválida. O código patrimonial deve ser um número.");
            scanner.nextLine(); // Limpa o buffer
        } catch (IllegalArgumentException | EntidadeNaoEncontradaException e) {
            // Captura as regras de negócio barradas pela Service (ex: código duplicado, setor inativo)
            System.out.println("\n[ERRO DE VALIDAÇÃO] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n[ERRO INESPERADO] Ocorreu um erro ao tentar cadastrar.");
        }
    }

    private void telaListarTodos() {
        System.out.println("\n-- LISTA DE ATIVOS --");
        HashMap<Integer, AtivoIndustrial> ativos = ativoController.listarTodos();

        if (ativos.isEmpty()) {
            System.out.println("Nenhum ativo cadastrado no momento.");
        } else {
            for (AtivoIndustrial ativo : ativos.values()) {
                // A formatação da impressão é 100% responsabilidade da View
                System.out.printf("ID: %d | Patrimônio: %d | Nome: %s | Status: %s | Setor: %s\n",
                        ativo.getId(),
                        ativo.getCodigoPatrimonial(),
                        ativo.getNome(),
                        ativo.getStatusAtivo(),
                        ativo.getSetor().getNome());
            }
        }
    }

    private void telaBuscarPorId() {
        System.out.print("\nDigite o ID do ativo que deseja buscar: ");
        try {
            int id = scanner.nextInt();
            scanner.nextLine();

            AtivoIndustrial ativo = ativoController.buscarPorId(id);
            System.out.println("\n-- ATIVO ENCONTRADO --");
            System.out.println(ativo.toString()); // Ou você pode fazer um print formatado personalizado

        } catch (InputMismatchException e) {
            System.out.println("\n[ERRO] O ID deve ser um número inteiro.");
            scanner.nextLine();
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("\n[ERRO] " + e.getMessage());
        }
    }

    private void telaEditar() {
        System.out.println("\n-- EDITAR ATIVO --");
        System.out.print("Digite o ID do ativo que deseja editar: ");

        try {
            int id = scanner.nextInt();
            scanner.nextLine(); // Consome a quebra de linha

            // Busca o ativo primeiro para garantir que existe e mostrar ao usuário qual ele está editando
            AtivoIndustrial ativoExistente = ativoController.buscarPorId(id);
            System.out.println("Editando o ativo: " + ativoExistente.getNome() + " (Patrimônio: " + ativoExistente.getCodigoPatrimonial() + ")");
            System.out.println("Dica: Deixe em branco (ou digite 0 para números) se quiser manter o valor atual.\n");

            System.out.print("Novo Código Patrimonial: ");
            String codigoInput = scanner.nextLine();
            int codigo = codigoInput.isBlank() ? 0 : Integer.parseInt(codigoInput);

            System.out.print("Novo Nome: ");
            String nome = scanner.nextLine();
            if (nome.isBlank()) nome = null;

            System.out.print("Novo Tipo: ");
            String tipo = scanner.nextLine();
            if (tipo.isBlank()) tipo = null;

            System.out.print("Novo Fabricante: ");
            String fabricante = scanner.nextLine();
            if (fabricante.isBlank()) fabricante = null;

            System.out.print("Novo Modelo: ");
            String modelo = scanner.nextLine();
            if (modelo.isBlank()) modelo = null;

            // Como a View lida puramente com os dados do usuário, para manter o Setor e Status atuais
            // no exemplo simples de console, enviaremos null para a controller.
            Setor novoSetor = null;
            StatusAtivo novoStatus = null;

            // Se o usuário quisesse alterar o setor, você faria a mesma lógica do telaCadastrar() aqui.
            // novoSetor = escolherSetor();

            ativoController.editarAtivo(id, codigo, nome, tipo, fabricante, modelo, novoSetor, novoStatus);
            System.out.println("\n[SUCESSO] Ativo atualizado com sucesso!");

        } catch (InputMismatchException | NumberFormatException e) {
            System.out.println("\n[ERRO] Entrada inválida. Esperava-se um número.");
        } catch (IllegalArgumentException | EntidadeNaoEncontradaException e) {
            System.out.println("\n[ERRO DE VALIDAÇÃO] " + e.getMessage());
        }
    }

    private void telaInativar() {
        System.out.print("\nDigite o ID do ativo que deseja inativar: ");
        try {
            int id = scanner.nextInt();
            scanner.nextLine();

            ativoController.inativarAtivo(id);
            System.out.println("\n[SUCESSO] O ativo foi inativado!");

        } catch (InputMismatchException e) {
            System.out.println("\n[ERRO] O ID deve ser um número inteiro.");
            scanner.nextLine();
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("\n[ERRO] " + e.getMessage());
        }
    }

    /**
     * Método auxiliar para simular a escolha de um Setor.
     * No seu projeto real, você provavelmente listará os setores através
     * da SetorController e pedirá para o usuário digitar o ID do setor desejado.
     */
    private Setor escolherSetor() {
        System.out.println("\n[Aviso] Vinculando a um setor padrão para demonstração...");
        // Retornando um setor ativo mockado apenas para a inserção não quebrar
        return new Setor("Manutenção", "Galpão 1", "Mecânica", "Reparos", StatusSetor.NORMAL);
    }
}