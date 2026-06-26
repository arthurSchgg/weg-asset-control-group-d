package model.repository;

import exception.entity.comum.EntidadeNaoEncontradaException;
import model.anotations.Identificador;
import model.anotations.VerificarNegativos;
import model.entity.Setor;

import java.util.HashMap;

public class SetorRepository {

    private HashMap<Integer, Setor> setores;

    public SetorRepository() {
        this.setores = new HashMap<Integer, Setor>();
    }

    public void salvar(Setor setor) {
        setores.put(setor.getId(), setor);
    }

    public void atualizar(@Identificador int id, String nome, String localizacao, int construtores, String funcao, String descricao) throws EntidadeNaoEncontradaException {
        Setor setor = buscarPorId(id);

        if (nome != null) setor.setNome(nome);
        if (localizacao != null) setor.setLocalizacao(localizacao);
        if (funcao != null) setor.setFuncao(funcao);
        if (descricao != null) setor.setDescricao(descricao);

        setor.setConstrutores(construtores);
    }

    @VerificarNegativos
    public Setor buscarPorId(int id) throws EntidadeNaoEncontradaException {

        Setor out = null;

        for (Setor setor : setores.values()) {
            if (setor.getId() == id) {
                out = setor;
            }
        }

        if (out != null) {
            return out;
        }

        throw new EntidadeNaoEncontradaException("Setor não encontrado");

    }

    public Setor buscarPorNome(String nome) throws EntidadeNaoEncontradaException {

        Setor out = null;

        for (Setor setor : setores.values()) {
            if (setor.getNome().equalsIgnoreCase(nome)) {
                out = setor;
            }
        }

        if (out != null) {
            return out;
        }

        throw new EntidadeNaoEncontradaException("Setor não encontrado.");

    }

    public HashMap<Integer, Setor> listarTodos() {
        return setores;
    }

}