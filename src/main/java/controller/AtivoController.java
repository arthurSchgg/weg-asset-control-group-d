package controller;

import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.AtivoIndustrial;
import model.entity.Setor;
import model.enums.StatusAtivo;
import model.service.AtivoService;

import java.util.HashMap;

public class AtivoController {
    private final AtivoService ativoService;

    public AtivoController(AtivoService ativoService) {
        this.ativoService = ativoService;
    }

    public void cadastrarAtivo(int codigoPatrimonial, String nome, String tipo, String fabricante,
                               String modelo, Setor setor) throws IllegalArgumentException, EntidadeNaoEncontradaException {
        ativoService.cadastrar(codigoPatrimonial, nome, tipo, fabricante, modelo, setor);
    }

    public void editarAtivo(int id, int codigoPatrimonial, String nome, String tipo, String fabricante,
                                String modelo, Setor setor, StatusAtivo status) throws IllegalArgumentException, EntidadeNaoEncontradaException {
        ativoService.editar(id, codigoPatrimonial, nome, tipo, fabricante, modelo, setor, status);
    }

    public void inativarAtivo(int id) throws EntidadeNaoEncontradaException {
        ativoService.inativar(id);
    }

    public HashMap<Integer, AtivoIndustrial> listarTodos() {
        return ativoService.listarTodos();
    }

    public HashMap<Integer, AtivoIndustrial> listarPorSetor(Setor setor) {
        return ativoService.listarPorSetor(setor);
    }

    public HashMap<Integer, AtivoIndustrial> listarPorStatus(StatusAtivo status) {
        return ativoService.listarPorStatus(status);
    }

    public AtivoIndustrial buscarPorId(int id) throws EntidadeNaoEncontradaException {
        return ativoService.buscarPorId(id);
    }

}
