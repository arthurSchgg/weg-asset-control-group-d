package model.entity;

import model.enums.StatusAtivo;

public class Setor {

    private final int id;
    private static int idContador = 1;

    private String nome;
    private String localizacao;
    private int funcionarios;
    private String funcao;
    private StatusAtivo statusAtivo;

    public Setor(String nome, String localizacao, int funcionarios, String funcao, StatusAtivo statusAtivo){
        this.nome = nome;
        this.localizacao = localizacao;
        this.funcionarios = funcionarios;
        this.funcao = funcao;
        this.statusAtivo = StatusAtivo.NORMAL;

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

    public int getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(int funcionarios) {
        this.funcionarios = funcionarios;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public StatusAtivo getStatusAtivo() {
        return statusAtivo;
    }

    public void setStatusAtivo(StatusAtivo statusAtivo) {
        this.statusAtivo = statusAtivo;
    }

    @Override
    public String toString() {
        return "Setor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", localizacao='" + localizacao + '\'' +
                ", funcionarios=" + funcionarios +
                ", funcao='" + funcao + '\'' +
                ", statusAtivo=" + statusAtivo +
                '}';
    }
}
