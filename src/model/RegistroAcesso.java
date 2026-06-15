package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import interfaces.Persistivel;

public class RegistroAcesso implements Persistivel {

    private int idAluno;
    private String nomeAluno;
    private LocalDateTime dataHoraEntrada;
    private LocalDateTime dataHoraSaida;

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public RegistroAcesso(int idAluno, String nomeAluno, LocalDateTime dataHoraEntrada, LocalDateTime dataHoraSaida) {
        this.idAluno = idAluno;
        this.nomeAluno = nomeAluno;
        this.dataHoraEntrada = dataHoraEntrada;
        this.dataHoraSaida = dataHoraSaida;
    }

    public int getIdAluno() {
        return idAluno;
    }

    public void setIdAluno(int idAluno) {
        this.idAluno = idAluno;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public LocalDateTime getDataHoraEntrada() {
        return dataHoraEntrada;
    }

    public void setDataHoraEntrada(LocalDateTime dataHoraEntrada) {
        this.dataHoraEntrada = dataHoraEntrada;
    }

    public LocalDateTime getDataHoraSaida() {
        return dataHoraSaida;
    }

    public void setDataHoraSaida(LocalDateTime dataHoraSaida) {
        this.dataHoraSaida = dataHoraSaida;
    }

    @Override
    public String toString() {
        String saida = (dataHoraSaida == null) ? "Ainda na academia" : dataHoraSaida.format(FORMATO);
        return "ID Aluno: " + idAluno
                + " | Nome: " + nomeAluno
                + " | Entrada: " + dataHoraEntrada.format(FORMATO)
                + " | Saida: " + saida;
    }

    @Override
    public String paraLinhaArquivo() {
        String saida = (dataHoraSaida == null) ? "null" : dataHoraSaida.format(FORMATO);
        return idAluno + ";" + nomeAluno + ";" + dataHoraEntrada.format(FORMATO) + ";" + saida;
    }

    public static RegistroAcesso fromLinhaArquivo(String linha) {
        String[] partes = linha.split(";");
        int idAluno = Integer.parseInt(partes[0]);
        String nome = partes[1];
        LocalDateTime entrada = LocalDateTime.parse(partes[2], FORMATO);
        LocalDateTime saida = partes[3].equals("null") ? null : LocalDateTime.parse(partes[3], FORMATO);
        return new RegistroAcesso(idAluno, nome, entrada, saida);
    }
}