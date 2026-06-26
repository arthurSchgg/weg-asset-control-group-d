package model.entity;

import model.enums.StatusAtivo;

public class Sensor {

    private int id;
    private int codigo;
    private String tipo;
    private AtivoIndustrial ativoIndustrial;
    private double valorAtual;
    private String unidadeMedida;
    private StatusAtivo statusAtivo;

    public Sensor(int id, int codigo, String tipo, AtivoIndustrial ativoIndustrial, double valorAtual,
                  String unidadeMedida, StatusAtivo statusAtivo) {
        this.id = id;
        this.codigo = codigo;
        this.tipo = tipo;
        this.ativoIndustrial = ativoIndustrial;
        this.valorAtual = valorAtual;
        this.unidadeMedida = unidadeMedida;
        this.statusAtivo = statusAtivo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public AtivoIndustrial getAtivoIndustrial() {
        return ativoIndustrial;
    }

    public void setAtivoIndustrial(AtivoIndustrial ativoIndustrial) {
        this.ativoIndustrial = ativoIndustrial;
    }

    public double getValorAtual() {
        return valorAtual;
    }

    public void setValorAtual(double valorAtual) {
        this.valorAtual = valorAtual;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public StatusAtivo getStatusAtivo() {
        return statusAtivo;
    }

    public void setStatusAtivo(StatusAtivo statusAtivo) {
        this.statusAtivo = statusAtivo;
    }

    @Override
    public String toString() {
        return "Sensor{" +
                "id=" + id +
                ", codigo=" + codigo +
                ", tipo='" + tipo + '\'' +
                ", ativoIndustrial=" + ativoIndustrial +
                ", valorAtual=" + valorAtual +
                ", unidadeMedida='" + unidadeMedida + '\'' +
                ", statusAtivo=" + statusAtivo +
                '}';
    }
}
