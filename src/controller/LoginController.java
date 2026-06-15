package controller;

import model.Usuario;
import utils.ArquivoUtil;

import java.util.ArrayList;
import java.util.List;

public class LoginController {

    private static final String ARQUIVO = "dados/usuarios.txt";

    public boolean existeUsuarioCadastrado() {
        List<String> linhas = ArquivoUtil.lerLinhas(ARQUIVO);
        return !linhas.isEmpty();
    }

    public void cadastrarUsuario(String login, String senha) {
        Usuario usuario = new Usuario(login, senha, "");
        ArquivoUtil.escreverLinhas(ARQUIVO, new ArrayList<>());
        ArquivoUtil.adicionarLinha(ARQUIVO, usuario.paraLinhaArquivo());
    }

    public Usuario buscarUsuario() {
        List<String> linhas = ArquivoUtil.lerLinhas(ARQUIVO);
        if (linhas.isEmpty()) {
            return null;
        }
        return Usuario.fromLinhaArquivo(linhas.get(0));
    }

    public boolean validarLogin(String login, String senha) {
        Usuario usuario = buscarUsuario();
        if (usuario == null) {
            return false;
        }
        return usuario.getLogin().equals(login) && usuario.getSenha().equals(senha);
    }

    public boolean senhaUsadaAnteriormente(String novaSenha) {
        Usuario usuario = buscarUsuario();
        if (usuario == null) {
            return false;
        }

        if (usuario.getSenha().equals(novaSenha)) {
            return true;
        }

        String anteriores = usuario.getSenhasAnteriores();
        if (anteriores.isEmpty()) {
            return false;
        }

        String[] senhas = anteriores.split(",");
        for (String s : senhas) {
            if (s.equals(novaSenha)) {
                return true;
            }
        }
        return false;
    }

    public void alterarSenha(String novaSenha) {
        Usuario usuario = buscarUsuario();
        if (usuario == null) {
            return;
        }

        String senhaAtual = usuario.getSenha();
        String anteriores = usuario.getSenhasAnteriores();

        List<String> historico = new ArrayList<>();
        if (!anteriores.isEmpty()) {
            for (String s : anteriores.split(",")) {
                historico.add(s);
            }
        }

        historico.add(0, senhaAtual);

        while (historico.size() > 3) {
            historico.remove(historico.size() - 1);
        }

        StringBuilder novoHistorico = new StringBuilder();
        for (int i = 0; i < historico.size(); i++) {
            novoHistorico.append(historico.get(i));
            if (i < historico.size() - 1) {
                novoHistorico.append(",");
            }
        }

        usuario.setSenha(novaSenha);
        usuario.setSenhasAnteriores(novoHistorico.toString());

        List<String> linhas = new ArrayList<>();
        linhas.add(usuario.paraLinhaArquivo());
        ArquivoUtil.escreverLinhas(ARQUIVO, linhas);
    }
}