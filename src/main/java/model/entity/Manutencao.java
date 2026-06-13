package model.entity;

import model.enums.StatusManutencao;

import java.time.LocalDate;

public class Manutencao {

    private final int id;
    private static int idContador = 1;

    private AtivoIndustrial ativoIndustrial;
    private Tecnico tecnico;

    private String descricaoProblema;
    private String observacaoTecnica;

    private StatusManutencao status;

    private LocalDate dataAbertura;
    private LocalDate dataFinalizacao;

    public Manutencao(AtivoIndustrial ativoIndustrial, String descricaoProblema) {

        setAtivoIndustrial(ativoIndustrial);
        setDescricaoProblema(descricaoProblema);

        this.status = StatusManutencao.ABERTA;
        this.dataAbertura = LocalDate.now();
        this.id = idContador++;
    }

    public int getId() {
        return id;
    }

    public AtivoIndustrial getAtivoIndustrial() {
        return ativoIndustrial;
    }

    public void setAtivoIndustrial(AtivoIndustrial ativoIndustrial) {
        if(ativoIndustrial != null){
            this.ativoIndustrial = ativoIndustrial;
        } else {
            throw new RuntimeException("ERRO: O ativo industrial não pode ser vazio.");
        }
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public void setTecnico(Tecnico tecnico) {
        if(tecnico != null){
            this.tecnico = tecnico;
        } else {
            throw new RuntimeException("ERRO: O técnico não pode ser vazio.");
        }
    }

    public String getDescricaoProblema() {
        return descricaoProblema;
    }

    public void setDescricaoProblema(String descricaoProblema) {
        if(!descricaoProblema.isBlank()){
            this.descricaoProblema = descricaoProblema;
        } else {
            throw new RuntimeException("ERRO: A descrição do problema não pode ser vazia.");
        }
    }

    public String getObservacaoTecnica() {
        return observacaoTecnica;
    }

    public void setObservacaoTecnica(String observacaoTecnica) {
        if(!observacaoTecnica.isBlank()){
            this.observacaoTecnica = observacaoTecnica;
        } else {
            throw new RuntimeException("ERRO: A observação técnica não pode ser vazia.");
        }
    }

    public StatusManutencao getStatus() {
        return status;
    }

    public void setStatus(StatusManutencao status) {
        this.status = status;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataFinalizacao() {
        return dataFinalizacao;
    }

    public void setDataFinalizacao(LocalDate dataFinalizacao) {
        this.dataFinalizacao = dataFinalizacao;
    }

    @Override
    public String toString() {
        return "Manutencao{" +
                "id=" + id +
                ", ativoIndustrial=" + ativoIndustrial +
                ", tecnico=" + tecnico +
                ", descricaoProblema='" + descricaoProblema + '\'' +
                ", observacaoTecnica='" + observacaoTecnica + '\'' +
                ", status=" + status +
                ", dataAbertura=" + dataAbertura +
                ", dataFinalizacao=" + dataFinalizacao +
                '}';
    }
}