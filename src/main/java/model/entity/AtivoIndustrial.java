package model.entity;

import model.enums.StatusAtivo;

public class AtivoIndustrial {

    private final int id;
    private static int idContador = 1;

    private int codigoPatrimonial;
    private String nome;
    private String tipo;
    private String fabricante;
    private String modelo;
    private Setor setor;
    private StatusAtivo statusAtivo;

    public AtivoIndustrial(int codigoPatrimonial, String nome, String tipo, String fabricante, String modelo,
                           Setor setor, StatusAtivo statusAtivo){
        this.codigoPatrimonial = codigoPatrimonial;
        this.nome = nome;
        this.tipo = tipo;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.setor = setor;
        this.statusAtivo = statusAtivo;
        this.id = idContador++;
    }

    public int getId() {
        return id;
    }

    public static int getIdContador() {
        return idContador;
    }

    public int getCodigoPatrimonial(){
        return  codigoPatrimonial;
    }

    public void setCodigoPatrimonial(int codigoPatrimonial){
        this.codigoPatrimonial = codigoPatrimonial;
    }

    public static void setIdContador(int idContador) {
        AtivoIndustrial.idContador = idContador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
    }

    public StatusAtivo getStatusAtivo() {
        return statusAtivo;
    }

    public void setStatusAtivo(StatusAtivo statusAtivo) {
        this.statusAtivo = statusAtivo;
    }

    @Override
    public String toString() {
        return "AtivoIndustrial{" +
                "id=" + id +
                ", codigoPatrimonial=" + codigoPatrimonial +
                ", nome='" + nome + '\'' +
                ", tipo='" + tipo + '\'' +
                ", fabricante='" + fabricante + '\'' +
                ", modelo='" + modelo + '\'' +
                ", setor=" + setor +
                ", statusAtivo=" + statusAtivo +
                '}';
    }
}
