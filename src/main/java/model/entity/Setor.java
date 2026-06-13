package model.entity;

import model.enums.StatusAtivo;

public class Setor {

    private final int id;
    private static int idContador = 1;

    private String nome;
    private String localizacao;
    private int contrutores;
    private String funcao;
    private String descricao;

    public Setor(String nome, String localizacao, int contrutores, String funcao, String descricao){
        this.nome = nome;
        this.localizacao = localizacao;
        this.contrutores = contrutores;
        this.funcao = funcao;
        this.descricao = descricao;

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

    public int getContrutores() {
        return contrutores;
    }

    public void setContrutores(int contrutores) {
        this.contrutores = contrutores;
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

    @Override
    public String toString() {
        return "Setor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", localizacao='" + localizacao + '\'' +
                ", contrutores=" + contrutores +
                ", funcao='" + funcao + '\'' +
                ", descricao='" + descricao + '\'' +
                '}';
    }
}
