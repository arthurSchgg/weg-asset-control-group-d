package model.entity;

public class Tecnico {

    private int id;

    private String nome;
    private String matricula;
    private String especialidade;
    private boolean ativo;

    public Tecnico(String nome, String matricula, String especialidade, boolean ativo) {

        setNome(nome);
        setMatricula(matricula);
        setEspecialidade(especialidade);
        setAtivo(ativo);

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (!nome.isBlank()) {
            this.nome = nome;
        } else {
            throw new RuntimeException("ERRO: O nome não pode ser vazio.");
        }
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if (!matricula.isBlank()) {
            this.matricula = matricula;
        } else {
            throw new RuntimeException("ERRO: A matrícula não pode ser vazia.");
        }
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        if (!especialidade.isBlank()) {
            this.especialidade = especialidade;
        } else {
            throw new RuntimeException("ERRO: A especialidade não pode ser vazia.");
        }
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return "Tecnico{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", matricula='" + matricula + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", ativo=" + ativo +
                '}';
    }
}