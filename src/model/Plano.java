package model;

public class Plano {

    private String nome;
    private String descricao;

    public Plano(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public static Plano criarPorNome(String nome) {
        switch (nome.toUpperCase()) {
            case "BASICO":
                return new Plano("BASICO", "Sem personal");
            case "PREMIUM":
                return new Plano("PREMIUM", "Personal 3 vezes por semana");
            case "VIP":
                return new Plano("VIP", "Personal todos os dias");
            default:
                return new Plano("BASICO", "Sem personal");
        }
    }

    @Override
    public String toString() {
        return nome + " (" + descricao + ")";
    }
}