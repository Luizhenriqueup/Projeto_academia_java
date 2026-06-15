package model;

import interfaces.Persistivel;

public class Usuario implements Persistivel {

    private String login;
    private String senha;
    private String senhasAnteriores;

    public Usuario(String login, String senha, String senhasAnteriores) {
        this.login = login;
        this.senha = senha;
        this.senhasAnteriores = senhasAnteriores;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getSenhasAnteriores() {
        return senhasAnteriores;
    }

    public void setSenhasAnteriores(String senhasAnteriores) {
        this.senhasAnteriores = senhasAnteriores;
    }

    @Override
    public String toString() {
        return "Login: " + login;
    }

    @Override
    public String paraLinhaArquivo() {
        return login + ";" + senha + ";" + senhasAnteriores;
    }

    public static Usuario fromLinhaArquivo(String linha) {
        String[] partes = linha.split(";");
        String login = partes[0];
        String senha = partes[1];
        String anteriores = partes.length > 2 ? partes[2] : "";
        return new Usuario(login, senha, anteriores);
    }
}