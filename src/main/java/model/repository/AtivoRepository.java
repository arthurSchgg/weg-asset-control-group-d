package model.repository;

import model.anotations.Identificador;
import model.anotations.VerificarNegativos;

import exception.entity.comum.EntidadeNaoEncontradaException;

import java.util.HashMap;
import model.entity.AtivoIndustrial;
import model.entity.Setor;
import model.enums.StatusAtivo;

public class AtivoRepository {

    private HashMap<Integer, AtivoIndustrial> ativos;

    public AtivoRepository() {
        ativos = new HashMap<Integer, AtivoIndustrial>();
    }

    public void salvar(AtivoIndustrial ativo) {
        ativos.put(ativo.getId(), ativo);
    }

    public void atualizar(@Identificador int id,
                          int codigoPatrimonial,
                          String nome,
                          String tipo,
                          String fabricante,
                          String modelo,
                          Setor setor,
                          StatusAtivo statusAtivo) throws EntidadeNaoEncontradaException {

        AtivoIndustrial ativo = buscarPorId(id);

        if (codigoPatrimonial != 0) ativo.setCodigoPatrimonial(codigoPatrimonial);
        if (nome != null) ativo.setNome(nome);
        if (tipo != null) ativo.setTipo(tipo);
        if (fabricante != null) ativo.setFabricante(fabricante);
        if (modelo != null) ativo.setModelo(modelo);
        if (setor != null) ativo.setSetor(setor);
        if (statusAtivo != null) ativo.setStatusAtivo(statusAtivo);
    }

    public void atualizar(@Identificador int codigoPatrimonial,
                          String nome,
                          String tipo,
                          String fabricante,
                          String modelo,
                          Setor setor,
                          StatusAtivo statusAtivo) throws EntidadeNaoEncontradaException {

        AtivoIndustrial ativo = buscarPorCodigo(codigoPatrimonial);

        if (nome != null) ativo.setNome(nome);
        if (tipo != null) ativo.setTipo(tipo);
        if (fabricante != null) ativo.setFabricante(fabricante);
        if (modelo != null) ativo.setModelo(modelo);
        if (setor != null) ativo.setSetor(setor);
        if (statusAtivo != null) ativo.setStatusAtivo(statusAtivo);
    }

    @VerificarNegativos
    public AtivoIndustrial buscarPorId(int id) throws EntidadeNaoEncontradaException{
        AtivoIndustrial out = ativos.get(id);
        if (out != null) { return out; }
        throw new EntidadeNaoEncontradaException("Ativo não encontrado.");
    }

    public AtivoIndustrial buscarPorCodigo(int codigoPatrimonial) throws EntidadeNaoEncontradaException{
        AtivoIndustrial out = null;
        for (AtivoIndustrial u : ativos.values()){
            if (u.getCodigoPatrimonial() == codigoPatrimonial) out = u;
        }
        if (out != null) return out;
        throw new EntidadeNaoEncontradaException("Ativo não encontrado.");
    }

    public HashMap<Integer, AtivoIndustrial> listarTodos(){
        return ativos;
    }

    public HashMap<Integer, AtivoIndustrial> listarPorSetor(Setor setorBuscado) {
        HashMap<Integer, AtivoIndustrial> ativosPorSetor = new HashMap<>();
        for (AtivoIndustrial ativo : ativos.values()) {
            if (ativo.getSetor() != null && ativo.getSetor() == setorBuscado) {
                ativosPorSetor.put(ativo.getId(), ativo);
            }
        }
        return ativosPorSetor;
        // O parâmetro vai pedir um setor, o for vai fazer a validação se o setor do parâmetro bate com o setor do
        // ativo, se bater, vai adicionar no HashMap e retornar o HashMap. Senão, vai adicionar nada. Retorna o HashMap.
    }

    public HashMap<Integer, AtivoIndustrial> listarPorStatus(StatusAtivo statusBuscado) {
        HashMap<Integer, AtivoIndustrial> ativosPorStatus = new HashMap<>();
        for (AtivoIndustrial ativo : ativos.values()) {
            if (ativo.getStatusAtivo() != null && ativo.getStatusAtivo() == statusBuscado) {
                ativosPorStatus.put(ativo.getId(), ativo);
            }
        }
        return ativosPorStatus;
    }

    public void inativar(@Identificador int id) throws EntidadeNaoEncontradaException {
        AtivoIndustrial ativo = buscarPorId(id);
        ativo.setStatusAtivo(StatusAtivo.INATIVO);
    }
}
