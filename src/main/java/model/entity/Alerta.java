package model.entity;

import model.enums.NivelAlerta;
import model.enums.StatusAlerta;

import java.time.LocalDate;

public class Alerta {

    private final int id;
    private static int idContador = 1;

    private AtivoIndustrial ativo;
    private Sensor sensor;
    private String descricao;
    private NivelAlerta nivel;
    private StatusAlerta status;
    private LocalDate dataAbertura;
    private LocalDate dataFechamento;

    public Alerta(int id, AtivoIndustrial ativo, Sensor sensor, String descricao, NivelAlerta nivel, StatusAlerta status
                    , LocalDate dataAbertura, LocalDate dataFechamento) {
        this.id = id;
        this.ativo = ativo;
        this.sensor = sensor;
        this.descricao = descricao;
        this.nivel = nivel;
        this.status = status;
        this.dataAbertura = dataAbertura;
        this.dataFechamento = dataFechamento;
    }

    public int getId() {
        return id;
    }

    public static int getIdContador() { return idContador; }

    public AtivoIndustrial getAtivo() {
        return ativo;
    }

    public void setAtivo(AtivoIndustrial ativo) {
        this.ativo = ativo;
    }

    public Sensor getSensor() {
        return sensor;
    }

    public void setSensor(Sensor sensor) {
        this.sensor = sensor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public NivelAlerta getNivel() {
        return nivel;
    }

    public void setNivel(NivelAlerta nivel) {
        this.nivel = nivel;
    }

    public StatusAlerta getStatus() {
        return status;
    }

    public void setStatus(StatusAlerta status) {
        this.status = status;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(LocalDate dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    @Override
    public String toString() {
        return "Alerta{" +
                "id: " + id +
                ", ativo: " + ativo +
                ", sensor: " + sensor +
                ", descricao: '" + descricao + '\'' +
                ", nivel: " + nivel +
                ", status: " + status +
                ", dataAbertura: " + dataAbertura +
                ", dataFechamento: " + dataFechamento +
                '}';
    }
}
