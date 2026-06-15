package controller;

import model.Aluno;
import model.Personal;
import java.util.ArrayList;
import java.util.List;

public class PersonalController {

    private static List<Personal> personais = new ArrayList<>();

    static {
        personais.add(new Personal(1, "Carlos"));
        personais.add(new Personal(2, "Ana"));
        personais.add(new Personal(3, "Marcos"));
        personais.add(new Personal(4, "Julia"));
        personais.add(new Personal(5, "Pedro"));
    }

    public List<Personal> listar() {
        return personais;
    }
    public boolean vincularAluno(Aluno aluno, int idPersonal) {

    Personal personalEscolhido = null;

    for (Personal p : personais) {
        if (p.getId() == idPersonal) {
            personalEscolhido = p;
            break;
        }
    }

    if (personalEscolhido == null) {
        return false;
    }

    if (personalEscolhido.getQuantidadeAlunos() >= 5) {
        return false;
    }

    aluno.setPersonal(personalEscolhido.getNome());
    personalEscolhido.setQuantidadeAlunos(
        personalEscolhido.getQuantidadeAlunos() + 1
    );

    return true;
}
}