package controller;

import model.Aluno;
import model.Plano;
import utils.ArquivoUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AlunoController {

    private static final String ARQUIVO = "dados/alunos.txt";

    public List<Aluno> listarAlunos() {
        List<Aluno> alunos = new ArrayList<>();
        List<String> linhas = ArquivoUtil.lerLinhas(ARQUIVO);

        for (String linha : linhas) {
            alunos.add(Aluno.fromLinhaArquivo(linha));
        }

        return alunos;
    }

    public void salvarAlunos(List<Aluno> alunos) {
        List<String> linhas = new ArrayList<>();
        for (Aluno aluno : alunos) {
            linhas.add(aluno.paraLinhaArquivo());
        }
        ArquivoUtil.escreverLinhas(ARQUIVO, linhas);
    }

    public int gerarProximoId() {
        List<Aluno> alunos = listarAlunos();
        int maiorId = 0;
        for (Aluno aluno : alunos) {
            if (aluno.getId() > maiorId) {
                maiorId = aluno.getId();
            }
        }
        return maiorId + 1;
    }

    public void cadastrarAluno(String nome, String cpf, int idade, String nomePlano, LocalDate dataInicio) {
        int id = gerarProximoId();
        Plano plano = Plano.criarPorNome(nomePlano);
        LocalDate dataVencimento = dataInicio.plusDays(30);

        Aluno aluno = new Aluno(id, nome, cpf, idade, plano, dataInicio, dataVencimento);

        List<Aluno> alunos = listarAlunos();
        alunos.add(aluno);
        salvarAlunos(alunos);
    }

    public Aluno buscarPorId(int id) {
        List<Aluno> alunos = listarAlunos();
        for (Aluno aluno : alunos) {
            if (aluno.getId() == id) {
                return aluno;
            }
        }
        return null;
    }

    public boolean removerAluno(int id) {
        List<Aluno> alunos = listarAlunos();
        Aluno alunoEncontrado = null;

        for (Aluno aluno : alunos) {
            if (aluno.getId() == id) {
                alunoEncontrado = aluno;
                break;
            }
        }

        if (alunoEncontrado == null) {
            return false;
        }

        alunos.remove(alunoEncontrado);
        salvarAlunos(alunos);
        return true;
    }

    public boolean atualizarPlano(int id, String nomePlano) {
        List<Aluno> alunos = listarAlunos();

        for (Aluno aluno : alunos) {
            if (aluno.getId() == id) {
                Plano novoPlano = Plano.criarPorNome(nomePlano);
                aluno.setPlano(novoPlano);
                salvarAlunos(alunos);
                return true;
            }
        }

        return false;
    }

    public boolean renovarPlano(int id) {
        List<Aluno> alunos = listarAlunos();

        for (Aluno aluno : alunos) {
            if (aluno.getId() == id) {
                LocalDate novaData = LocalDate.now();
                aluno.setDataInicio(novaData);
                aluno.setDataVencimento(novaData.plusDays(30));
                salvarAlunos(alunos);
                return true;
            }
        }

        return false;
    }
    public Aluno buscarPorCpf(String cpf) {

    List<Aluno> alunos = listarAlunos();

    for (Aluno aluno : alunos) {
        if (aluno.getCpf().equals(cpf)) {
            return aluno;
        }
    }
    return null;
}
}