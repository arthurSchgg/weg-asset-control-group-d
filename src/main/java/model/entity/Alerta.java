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
    private NivelAlerta nivelAlerta;
    private StatusAlerta statusAlerta;
    private LocalDate dataAbertura;
    private LocalDate dataFechamento;

    public Alerta(int id, AtivoIndustrial ativo, Sensor sensor, String descricao, NivelAlerta nivelAlerta, StatusAlerta statusAlerta
                    , LocalDate dataAbertura, LocalDate dataFechamento) {

        this.ativo = ativo;
        this.sensor = sensor;
        this.descricao = descricao;
        this.nivelAlerta = nivelAlerta;
        this.statusAlerta = statusAlerta;
        this.dataAbertura = dataAbertura;
        this.dataFechamento = dataFechamento;
        this.id = idContador++;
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
        return nivelAlerta;
    }

    public void setNivel(NivelAlerta nivelAlerta) {
        this.nivelAlerta = nivelAlerta;
    }

    public StatusAlerta getStatus() {
        return statusAlerta;
    }

    public void setStatus(StatusAlerta statusAlerta) {
        this.statusAlerta = statusAlerta;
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
                ", nivel: " + nivelAlerta +
                ", status: " + statusAlerta +
                ", dataAbertura: " + dataAbertura +
                ", dataFechamento: " + dataFechamento +
                '}';
    }
}
