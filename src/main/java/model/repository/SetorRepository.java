package model.repository;

import model.anotations.Identificador;
import model.anotations.VerificarNegativos;

import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.Setor;
import model.enums.StatusSetor;


import java.util.HashMap;

public class SetorRepository {

    private HashMap<Integer, Setor> setores;

    public SetorRepository() { setores = new HashMap<Integer, Setor>(); }

    public void salvar(Setor setor) { setores.put(setor.getId(), setor); }

    public void atualizar(@Identificador int id,
                          String nome,
                          String localizacao,
                          String funcao,
                          String descricao,
                          StatusSetor statusSetor) throws EntidadeNaoEncontradaException {

        Setor setor = buscarPorId(id);

        setor.setNome(nome);
        setor.setLocalizacao(localizacao);
        setor.setFuncao(funcao);
        setor.setDescricao(descricao);
        setor.setStatus(statusSetor);
    }

    @VerificarNegativos
    public Setor buscarPorId(int id) throws EntidadeNaoEncontradaException{
        Setor out = setores.get(id);
        if (out != null) { return out; }
        throw new EntidadeNaoEncontradaException("Setor não encontrado.");
    }

    public Setor buscarPorNome(String nome) throws EntidadeNaoEncontradaException {
        Setor out = null;
        for (Setor u : setores.values()) {
            if (u.getNome().equalsIgnoreCase(nome)) out = u;
        }
        if (out != null) return out;
        throw new EntidadeNaoEncontradaException("Setor não encontrado.");
    }

    public HashMap<Integer, Setor> listarTodos() {
        return setores;
    }

    public void inativar(@Identificador int id) throws EntidadeNaoEncontradaException {
        Setor setor = buscarPorId(id);
        setor.setStatus(StatusSetor.INATIVO);
    }
}
