package model.service;

import model.entity.AtivoIndustrial;
import model.entity.Setor;
import model.enums.StatusAtivo;
import model.repository.AtivoRepository;

public class AtivoService {
    private final AtivoRepository ativoRepository;

    public AtivoService(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }

    public AtivoIndustrial autenticar(int codigoPatrimonial, String nome, String tipo, Setor setor, StatusAtivo status) {
        if (codigoPatrimonial == 0) {

        }
        return null;
    }
}
