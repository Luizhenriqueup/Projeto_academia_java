package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Aluno extends Pessoa {

    private Plano plano;
    private LocalDate dataInicio;
    private LocalDate dataVencimento;
    private String personal;

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Aluno(int id, String nome, String cpf, int idade, Plano plano, LocalDate dataInicio, LocalDate dataVencimento) {
        super(id, nome, cpf, idade);
        this.plano = plano;
        this.dataInicio = dataInicio;
        this.dataVencimento = dataVencimento;
        this.personal = "Nenhum";
    }

    public Plano getPlano() {
        return plano;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }
    
    public String getPersonal() {
    return personal;

    }

    public void setPersonal(String personal) {
    this.personal = personal;
}


    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getStatus() {
        LocalDate hoje = LocalDate.now();
        if (hoje.isAfter(dataVencimento)) {
            return "Vencido";
        }
        return "Ativo";
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Nome: " + nome
                + " | CPF: " + cpf
                + " | Idade: " + idade
                + " | Plano: " + plano.getNome()
                + " | Inicio: " + dataInicio.format(FORMATO_DATA)
                + " | Vencimento: " + dataVencimento.format(FORMATO_DATA)
                + " | Status: " + getStatus()
                + " | Personal: " + personal;
    }

    @Override
    public String paraLinhaArquivo() {
        return id + ";" + nome + ";" + cpf + ";" + idade + ";" + plano.getNome() + ";"
                + dataInicio.format(FORMATO_DATA) + ";" + dataVencimento.format(FORMATO_DATA);
    }

    public static Aluno fromLinhaArquivo(String linha) {
        String[] partes = linha.split(";");
        int id = Integer.parseInt(partes[0]);
        String nome = partes[1];
        String cpf = partes[2];
        int idade = Integer.parseInt(partes[3]);
        Plano plano = Plano.criarPorNome(partes[4]);
        LocalDate inicio = LocalDate.parse(partes[5], FORMATO_DATA);
        LocalDate vencimento = LocalDate.parse(partes[6], FORMATO_DATA);
        return new Aluno(id, nome, cpf, idade, plano, inicio, vencimento);
    }
}