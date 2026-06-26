package model.entity;

import model.enums.StatusAtivo;

public class Setor {

    private final int id;
    private static int idContador = 1;

    private String nome;
    private String localizacao;
    private int construtores;
    private String funcao;
    private String descricao;
    private StatusAtivo status;

    public Setor(String nome, String localizacao, int construtores, String funcao, String descricao, StatusAtivo status){
        this.nome = nome;
        this.localizacao = localizacao;
        this.construtores = construtores;
        this.funcao = funcao;
        this.descricao = descricao;
        this.status = status;

        this.id = idContador++;
    }

    public int getId() {
        return id;
    }

    public static int getIdContador() {
        return idContador;
    }

    public static void setIdContador(int idContador) {
        Setor.idContador = idContador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (!nome.isBlank()){
            this.nome = nome;
        } else {
            throw new RuntimeException("ERRO: O nome não pode ser vazio.");
        }
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public int getConstrutores() {
        return construtores;
    }

    public void setConstrutores(int construtores) {
        this.construtores = construtores;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public String getDescricao(){
        return descricao;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public StatusAtivo getStatus() { return status; }

    public void setStatus(StatusAtivo status) { this.status = status; }

    public boolean isAtivo() {
        return this.status == StatusAtivo.NORMAL;
    }

    @Override
    public String toString() {
        return "Setor{" +
                "id: " + id +
                ", nome: '" + nome + '\'' +
                ", localizacao: '" + localizacao + '\'' +
                ", construtores: " + construtores +
                ", funcao: '" + funcao + '\'' +
                ", descricao: '" + descricao + '\'' +
                ", status: " + status +
                '}';
    }

}
