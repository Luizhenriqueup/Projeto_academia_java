package model;

public class Personal {

    private int id;
    private String nome;
    private int quantidadeAlunos;

    public Personal(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.quantidadeAlunos = 0;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidadeAlunos() {
        return quantidadeAlunos;
    }

    public void setQuantidadeAlunos(int quantidadeAlunos) {
        this.quantidadeAlunos = quantidadeAlunos;
    }
}