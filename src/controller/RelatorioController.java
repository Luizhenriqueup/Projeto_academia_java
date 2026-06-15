package controller;

import model.Aluno;
import model.RegistroAcesso;

import java.util.ArrayList;
import java.util.List;

public class RelatorioController {

    private AlunoController alunoController;
    private RegistroAcessoController registroController;

    public RelatorioController() {
        this.alunoController = new AlunoController();
        this.registroController = new RegistroAcessoController();
    }

    public List<Aluno> listarAlunosAtivos() {
        List<Aluno> ativos = new ArrayList<>();
        for (Aluno aluno : alunoController.listarAlunos()) {
            if (aluno.getStatus().equals("Ativo")) {
                ativos.add(aluno);
            }
        }
        return ativos;
    }

    public List<Aluno> listarAlunosVencidos() {
        List<Aluno> vencidos = new ArrayList<>();
        for (Aluno aluno : alunoController.listarAlunos()) {
            if (aluno.getStatus().equals("Vencido")) {
                vencidos.add(aluno);
            }
        }
        return vencidos;
    }

    public int contarPorPlano(String nomePlano) {
        int total = 0;
        for (Aluno aluno : alunoController.listarAlunos()) {
            if (aluno.getPlano().getNome().equalsIgnoreCase(nomePlano)) {
                total++;
            }
        }
        return total;
    }

    public List<RegistroAcesso> historicoAcessos() {
        return registroController.listarRegistros();
    }
}