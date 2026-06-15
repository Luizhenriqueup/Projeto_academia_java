package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ValidacaoUtil {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static boolean cpfValido(String cpf) {
        return cpf != null && cpf.matches("\\d{11}");
    }

    public static boolean nomeValido(String nome) {
        return nome != null && !nome.trim().isEmpty();
    }

    public static boolean numeroInteiroValido(String texto) {
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean dataValida(String data) {
        try {
            LocalDate.parse(data, FORMATO_DATA);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static LocalDate converterParaData(String data) {
        return LocalDate.parse(data, FORMATO_DATA);
    }

    public static boolean planoValido(String plano) {
        String p = plano.toUpperCase();
        return p.equals("BASICO") || p.equals("PREMIUM") || p.equals("VIP");
    }
}