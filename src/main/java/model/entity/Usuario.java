package model.entity;

import model.anotations.NotNull;
import model.anotations.Unique;
import model.enums.PerfilAcesso;

public class Usuario {

    private int id;

    @NotNull
    private String nome;

    @Unique
    @NotNull
    private String login;

    @NotNull
    private String senha;
    private boolean ativo;

    @NotNull
    private PerfilAcesso perfilAcesso;

    public Usuario(String nome, String login, String senha, boolean ativo, PerfilAcesso perfilAcesso){

        setNome(nome);
        setLogin(login);
        setSenha(senha);
        setPerfilAcesso(perfilAcesso);

        this.ativo = ativo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id){
        this.id = id;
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

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        if(!login.isBlank()){
            this.login = login;
        } else {
            throw new RuntimeException("ERRO: O login não pode ser vazio.");
        }
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        if(!senha.isBlank()){
            this.senha = senha;
        } else {
            throw new RuntimeException("ERRO: A senha não pode ser vazia.");
        }
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public PerfilAcesso getPerfilAcesso() {
        return perfilAcesso;
    }

    public void setPerfilAcesso(PerfilAcesso perfilAcesso) {
        if(perfilAcesso != null){
            this.perfilAcesso = perfilAcesso;
        } else {
            throw new RuntimeException("ERRO: O perfil de acesso não pode ser vazio.");
        }
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id: " + id +
                ", nome: '" + nome + '\'' +
                ", login: '" + login + '\'' +
                ", ativo: " + ativo +
                ", perfilAcesso: " + perfilAcesso +
                '}';
    }

    public PerfilAcesso getNivelAcesso() {
        return perfilAcesso;
    }
}
