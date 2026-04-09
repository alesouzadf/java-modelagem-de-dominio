package utils;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Validador {

    private Validador() {
    }

    public static final String MSG_ERRO = "Erro genérico";

    public static List<String> combinar(String... erros) {
        if (erros == null || erros.length == 0)
            return List.of();

        Set<String> errosUnicos = new LinkedHashSet<>();

        for (String erro : erros) {
            if (erro != null && !erro.trim().isBlank()) {
                errosUnicos.add(erro);
            }
        }
        return errosUnicos.isEmpty() ? List.of() : List.copyOf(errosUnicos);
    }

    public static String naoNulo(Object objeto, String erro) {
        return objeto != null ? null : erro;
    }

    public static String naoVazio(String valor, String erro) {
        if (naoNulo(valor, erro) != null)
            return erro;
        return !valor.trim().isBlank() ? null : erro;
    }
}
