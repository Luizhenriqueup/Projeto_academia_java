package controller;

import model.RegistroAcesso;
import utils.ArquivoUtil;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistroAcessoController {

    private static final String ARQUIVO = "dados/registros.txt";

    public List<RegistroAcesso> listarRegistros() {
        List<RegistroAcesso> registros = new ArrayList<>();
        List<String> linhas = ArquivoUtil.lerLinhas(ARQUIVO);

        for (String linha : linhas) {
            registros.add(RegistroAcesso.fromLinhaArquivo(linha));
        }

        return registros;
    }

    public void salvarRegistros(List<RegistroAcesso> registros) {
        List<String> linhas = new ArrayList<>();
        for (RegistroAcesso registro : registros) {
            linhas.add(registro.paraLinhaArquivo());
        }
        ArquivoUtil.escreverLinhas(ARQUIVO, linhas);
    }

    public void registrarEntrada(int idAluno, String nomeAluno) {
        RegistroAcesso registro = new RegistroAcesso(idAluno, nomeAluno, LocalDateTime.now(), null);
        List<RegistroAcesso> registros = listarRegistros();
        registros.add(registro);
        salvarRegistros(registros);
    }

    public boolean registrarSaida(int idAluno) {
        List<RegistroAcesso> registros = listarRegistros();

        for (int i = registros.size() - 1; i >= 0; i--) {
            RegistroAcesso registro = registros.get(i);
            if (registro.getIdAluno() == idAluno && registro.getDataHoraSaida() == null) {
                registro.setDataHoraSaida(LocalDateTime.now());
                salvarRegistros(registros);
                return true;
            }
        }

        return false;
    }

    public boolean alunoEstaDentro(int idAluno) {
        List<RegistroAcesso> registros = listarRegistros();

        for (int i = registros.size() - 1; i >= 0; i--) {
            RegistroAcesso registro = registros.get(i);
            if (registro.getIdAluno() == idAluno) {
                return registro.getDataHoraSaida() == null;
            }
        }

        return false;
    }
}