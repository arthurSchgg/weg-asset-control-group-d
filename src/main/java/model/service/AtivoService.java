package model.service;

import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.AtivoIndustrial;
import model.entity.Setor;
import model.enums.StatusAtivo;
import model.repository.AtivoRepository;

import java.util.HashMap;

public class AtivoService {
    private final AtivoRepository ativoRepository;

    public AtivoService(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }

    public void cadastrar(int codigoPatrimonial, String nome, String tipo, String fabricante,
                                     String modelo, Setor setor) throws IllegalArgumentException {
        if (codigoPatrimonial <= 0) {
            throw new IllegalArgumentException("O código patrimonial é obrigatório e deve ser um valor positivo.");
        }

        if (isCodigoPatrimonialDuplicado(codigoPatrimonial)) {
            throw new IllegalArgumentException("O código patrimonial já está em uso.");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome é obrigatório e não pode ser vazio.");
        }

        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("O tipo é obrigatório e não pode ser vazio.");
        }

        if (setor == null) {
            throw new IllegalArgumentException("O setor é obrigatório");
        }

        if (!setor.isAtivo()) {
            throw new IllegalArgumentException("O setor precisa estar ativo para cadastrá-lo.");
        }

        StatusAtivo statusInicial = StatusAtivo.NORMAL;
        AtivoIndustrial novoAtivo = new AtivoIndustrial(codigoPatrimonial, nome, tipo, fabricante, modelo, setor, statusInicial);
        ativoRepository.salvar(novoAtivo);
    }

    public void editar(int id, int codigoPatrimonial, String nome, String tipo, String fabricante,
                       String modelo, Setor setor, StatusAtivo statusAtivo) throws EntidadeNaoEncontradaException {

        AtivoIndustrial ativoExistente = ativoRepository.buscarPorId(id);

        if(codigoPatrimonial != 0 && codigoPatrimonial != ativoExistente.getCodigoPatrimonial()) {
            if (codigoPatrimonial <=0) {
                throw new IllegalArgumentException("O código patrimonial deve ser um valor positivo.");
            }
            if (isCodigoPatrimonialDuplicado(codigoPatrimonial)) {
                throw new IllegalArgumentException("O código patrimonial já está em uso.");
            }
        }

        if (nome != null && nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        if (tipo != null && tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("Tipo não pode ser vazio.");
        }
        if (setor != null && !setor.isAtivo()) {
            throw new IllegalArgumentException("Não é possível mover o ativo para um setor inativo.");
        }

        ativoRepository.atualizar(id, codigoPatrimonial, nome, tipo, fabricante, modelo, setor, statusAtivo);
    }

    public void inativar(int id) throws EntidadeNaoEncontradaException {
        AtivoIndustrial ativo = ativoRepository.buscarPorId(id);
        ativoRepository.inativar(id);
    }

    public HashMap<Integer, AtivoIndustrial> listarTodos() {
        return ativoRepository.listarTodos();
    }

    public HashMap<Integer, AtivoIndustrial> listarPorSetor(Setor setor) {
        if (setor == null) {
            throw new IllegalArgumentException("O setor não pode ser nulo.");
        }
        return ativoRepository.listarPorSetor(setor);
    }

    public HashMap<Integer, AtivoIndustrial> listarPorStatus(StatusAtivo status) {
        if (status == null) {
            throw new IllegalArgumentException("O status não pode ser nulo.");
        }
        return ativoRepository.listarPorStatus(status);
    }

    public AtivoIndustrial buscarPorId(int id) throws EntidadeNaoEncontradaException {
        return ativoRepository.buscarPorId(id);
    }

    private boolean isCodigoPatrimonialDuplicado(int codigoPatrimonial) {
        try {
            ativoRepository.buscarPorCodigo(codigoPatrimonial);
            return true; // Caso verdadeiro = duplicado
        } catch (EntidadeNaoEncontradaException e) {
            return false; // Caso seja falso = código disponível
        }
    }
}
