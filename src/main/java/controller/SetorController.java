package controller;

import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.Setor;
import model.enums.StatusSetor;
import model.service.SetorService;

import java.util.HashMap;

public class SetorController {
    private final SetorService setorService;

    public SetorController(SetorService setorService) { this.setorService = setorService; }

    public void cadastrarSetor(String nome, String localizacao, String funcao, String descricao)
            throws IllegalArgumentException, EntidadeNaoEncontradaException {
        setorService.cadastrar(nome, localizacao, funcao, descricao);
    }

    public void editarSetor(int id, String nome, String localizacao, String funcao, String descricao, StatusSetor statusSetor)
            throws IllegalArgumentException, EntidadeNaoEncontradaException {
        setorService.editar(id, nome, localizacao, funcao, descricao, statusSetor);
    }

    public void inativarSetor(int id) throws EntidadeNaoEncontradaException {
        setorService.inativar(id);
    }

    public HashMap<Integer, Setor> listarTodos() {
        return setorService.listarTodos();
    }

    public Setor buscarPorId(int id) throws EntidadeNaoEncontradaException {
        return setorService.buscarPorId(id);
    }

}
