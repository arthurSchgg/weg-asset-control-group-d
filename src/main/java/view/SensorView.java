package view;

import java.util.Scanner;
import controller.SensorController;
import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.AtivoIndustrial;
import model.entity.Sensor;
import model.enums.StatusAtivo;

import java.util.HashMap;

public class SensorView {
    Scanner leia;
    SensorController sensorController;

    public void setSensorController(SensorController sensorController) {
        this.sensorController = sensorController;
    }

    public SensorView() {
        leia = new Scanner(System.in);
    }

    public void menuSensor() {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║      Menu de Sensores      ║");
        System.out.println("╠════════════════════════════╣");
        System.out.println("║ 1. Listar Sensores         ║");
        System.out.println("║ 2. Buscar Sensor por ID    ║");
        System.out.println("║ 3. Cadastrar Sensor        ║");
        System.out.println("║ 4. Atualizar Valor por ID  ║");
        System.out.println("║ 5. Atualizar Valor por Cod ║");
        System.out.println("║ 6. Inativar Sensor         ║");
        System.out.println("║ 0. Voltar                  ║");
        System.out.println("╚════════════════════════════╝");
    }

    public void listarSensores() {
        HashMap<Integer, Sensor> sensores = sensorController.listaSensores();

        System.out.println("--------------------------------------");
        System.out.println("           Lista de Sensores          ");
        System.out.println("--------------------------------------");

        if (sensores.isEmpty()) {
            System.out.println("Nenhum sensor cadastrado!");
            return;
        }

        for (Sensor s : sensores.values()) {
            imprimirSensor(s);
        }
    }

    public void buscarSensorPorId() {
        System.out.print("Digite o ID do sensor: ");
        int id = Integer.parseInt(leia.nextLine());

        try {
            Sensor sensor = sensorController.BuscarPorID(id);
            imprimirSensor(sensor);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void cadastrarSensor() {
        System.out.println("Cadastro de novo sensor");
        System.out.println("------------------------------");

        System.out.print("Código: ");
        int codigo = Integer.parseInt(leia.nextLine());

        System.out.print("Tipo: ");
        String tipo = leia.nextLine();

        // TODO: pendente de AtivoIndustrialController/Repository para buscar o vínculo real
        AtivoIndustrial ativoIndustrial = null;
        System.out.println("[AVISO] Vínculo com Ativo Industrial ainda não implementado.");

        System.out.print("Valor atual: ");
        double valor = Double.parseDouble(leia.nextLine());

        System.out.print("Unidade de medida: ");
        String unidade = leia.nextLine();

        System.out.print("Status (ATIVO/INATIVO): ");
        StatusAtivo status = StatusAtivo.valueOf(leia.nextLine().toUpperCase());

        Sensor novoSensor = new Sensor(0, codigo, tipo, ativoIndustrial, valor, unidade, status);

        String resultado = sensorController.cadastrar(novoSensor);
        System.out.println(resultado);
    }

    public void atualizarValorPorId() {
        System.out.print("ID do sensor: ");
        int id = Integer.parseInt(leia.nextLine());

        System.out.print("Novo valor: ");
        double valor = Double.parseDouble(leia.nextLine());

        try {
            sensorController.atualizarValorPorID(id, valor);
            System.out.println("Valor atualizado com sucesso!");
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public void atualizarValorPorCodigo() {
        System.out.print("Código do sensor: ");
        int codigo = Integer.parseInt(leia.nextLine());

        System.out.print("Novo valor: ");
        double valor = Double.parseDouble(leia.nextLine());

        sensorController.atualizarValorPorCodigo(codigo, valor);
        System.out.println("Valor atualizado com sucesso!");
    }

    public void inativarSensor() {
        System.out.print("ID do sensor a inativar: ");
        int id = Integer.parseInt(leia.nextLine());

        try {
            Sensor sensor = sensorController.BuscarPorID(id);
            sensorController.inativarSensor(sensor);
            System.out.println("Sensor inativado com sucesso!");
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void imprimirSensor(Sensor s) {
        System.out.println("ID: " + s.getId()
                + " | Código: " + s.getCodigo()
                + " | Tipo: " + s.getTipo()
                + " | Ativo Vinculado: " + (s.getAtivoIndustrial() != null ? s.getAtivoIndustrial().getId() : "-")
                + " | Valor: " + s.getValorAtual()
                + " | Unidade: " + s.getUnidadeMedida()
                + " | Status: " + s.getStatusAtivo());
    }
}