package model.entity;

import model.enums.StatusAtivo;
import model.enums.StatusSetor;

public class Setor {

    private final int id;
    private static int idContador = 1;
    private String nome;
    private String localizacao;
    private String funcao;
    private String descricao;
    private StatusSetor status;

    public Setor(String nome, String localizacao, String funcao, String descricao, StatusSetor status){
        this.nome = nome;
        this.localizacao = localizacao;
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

    public StatusSetor getStatus() { return status; }

    public void setStatus(StatusSetor status) { this.status = status; }

    public boolean isAtivo() {
        return this.status == StatusSetor.NORMAL;
    }

    @Override
    public String toString() {
        return "Setor{" +
                "id: " + id +
                ", nome: '" + nome + '\'' +
                ", localizacao: '" + localizacao + '\'' +
                ", funcao: '" + funcao + '\'' +
                ", descricao: '" + descricao + '\'' +
                ", status: " + status +
                '}';
    }

}
