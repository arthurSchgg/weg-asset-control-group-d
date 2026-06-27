package model.service;

import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.AtivoIndustrial;
import model.entity.Setor;
import model.enums.StatusSetor;
import model.repository.SetorRepository;
import java.util.HashMap;

public class SetorService {

    private final SetorRepository setorRepository;
    private final AtivoService ativoService;

    public SetorService(SetorRepository setorRepository, AtivoService ativoService) {
        this.setorRepository = setorRepository;
        this.ativoService = ativoService;
    }

    public void cadastrar(String nome, String localizacao, String funcao, String descricao)
            throws IllegalArgumentException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do setor é obrigatório");
        }
        if (isNomeDuplicado(nome)) {
            throw new IllegalArgumentException("O nome do setor já está em uso.");
        }

        StatusSetor statusInicial = StatusSetor.ATIVO; // Usando o StatusSetor correto
        Setor setor = new Setor(nome, localizacao, funcao, descricao, statusInicial);
        setorRepository.salvar(setor);
    }

    public void editar(int id, String nome, String localizacao, String funcao, String descricao, StatusSetor status)
            throws EntidadeNaoEncontradaException, IllegalArgumentException {

        Setor setorExistente = setorRepository.buscarPorId(id);

        if (nome != null && nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do setor é obrigatório e não pode ser vazio.");
        }

        if (nome != null && !nome.equals(setorExistente.getNome())) {
            if (isNomeDuplicado(nome)) {
                throw new IllegalArgumentException("O nome do setor já está em uso por outro setor.");
            }
        }

        setorRepository.atualizar(id, nome, localizacao, funcao, descricao, status);
    }

    public void inativar(int id) throws EntidadeNaoEncontradaException, IllegalStateException {
        Setor setor = setorRepository.buscarPorId(id);

        // Verifica se existem ativos na AtivoService vinculados a este objeto setor
        HashMap<Integer, AtivoIndustrial> ativosVinculados = ativoService.listarPorSetor(setor);

        if (!ativosVinculados.isEmpty()) {
            throw new IllegalStateException("Não é possível inativar o setor '" + setor.getNome() +
                    "', pois existem " + ativosVinculados.size() +
                    " ativo(s) vinculado(s) a ele.");
        }

        setorRepository.inativar(id);
    }

    public HashMap<Integer, Setor> listarTodos() {
        return setorRepository.listarTodos();
    }

    public Setor buscarPorId(int id) throws EntidadeNaoEncontradaException {
        return setorRepository.buscarPorId(id);
    }

    private boolean isNomeDuplicado(String nome) {
        try {
            setorRepository.buscarPorNome(nome);
            return true;
        } catch (EntidadeNaoEncontradaException e) {
            return false;
        }
    }
}