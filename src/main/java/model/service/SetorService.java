package model.service;

import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.Setor;
import model.enums.StatusAtivo;
import model.repository.AtivoRepository;
import model.repository.SetorRepository;

import java.util.HashMap;

public class SetorService {

    private SetorRepository setorRepository;
    private AtivoRepository ativoRepository;

    public SetorService(SetorRepository setorRepository, AtivoRepository ativoRepository) {
        this.setorRepository = setorRepository;
        this.ativoRepository = ativoRepository;
    }

    public void cadastrarSetor(Setor setor) throws EntidadeNaoEncontradaException {

        if (setor.getNome().isBlank()) {
            throw new RuntimeException("ERRO: O nome do setor é obrigatório.");
        }

        try {
            setorRepository.buscarPorNome(setor.getNome());
            throw new RuntimeException("ERRO: Já existe um setor com esse nome.");
        } catch (EntidadeNaoEncontradaException e) {
            setorRepository.salvar(setor);
        }
    }

    public HashMap<Integer, Setor> listarSetores() {
        return setorRepository.listarTodos();
    }

    public void editarSetor(int id, String nome, String localizacao, int construtores, String funcao, String descricao) throws EntidadeNaoEncontradaException {

        if (nome != null && nome.isBlank()) {
            throw new RuntimeException("ERRO: O nome do setor é obrigatório.");
        }

        if (nome != null) {
            try {
                Setor setorExistente = setorRepository.buscarPorNome(nome);

                if (setorExistente.getId() != id) {
                    throw new RuntimeException("ERRO: Já existe um setor com esse nome.");
                }

            } catch (EntidadeNaoEncontradaException e) {
                // Nome disponível.
            }
        }

        setorRepository.atualizar(id, nome, localizacao, construtores, funcao, descricao);
    }

    public void inativarSetor(int id) throws EntidadeNaoEncontradaException {

        Setor setor = setorRepository.buscarPorId(id);

        if (!ativoRepository.listarPorSetor(setor).isEmpty()) {
            throw new RuntimeException("ERRO: Não é possível inativar um setor que possui ativos vinculados.");
        }

        setor.setStatus(StatusAtivo.INATIVO);
    }
}