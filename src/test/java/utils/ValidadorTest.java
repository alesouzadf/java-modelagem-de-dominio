package utils;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;

import org.junit.jupiter.api.Test;

public class ValidadorTest {

    public static final String MSG_ERRO = "Erro genérico";

    @Test
    void deveRetornarListaVaziaQuandoNenhumErroForInformado() {
        assertTrue(Validador.combinar().isEmpty());
    }

    @Test
    void deveRetornarListaVaziaQuandoTodosErrosForemNulosOuVazios() {
        assertTrue(Validador.combinar(null, "", "   ").isEmpty());
    }

    @Test
    void deveRetornarListaComErrosUnicos() {
        var erros = Validador.combinar(
                Validador.naoVazio("xyz", MSG_ERRO),
                Validador.naoVazio("   ", "Erro 1"),
                Validador.naoNulo("Abc", MSG_ERRO),
                Validador.naoNulo(null, "Erro 2"));
        assertEquals(2, erros.size());
        assertTrue(erros.contains("Erro 1"));
        assertTrue(erros.contains("Erro 2"));
    }

    @Test
    void deveRetornarListaComNull() {
        assertEquals(Validador.combinar((String[]) null), Collections.emptyList());
    }

    @Test
    void deveRetornarListaDeErrosComNull() {
        var erros = Validador.combinar(
                Validador.naoVazio("xyz", MSG_ERRO),
                Validador.naoVazio("   ", "Erro 1"),
                Validador.naoNulo("Abc", MSG_ERRO),
                Validador.naoNulo(null, "Erro 2"),
                null);
        assertEquals(2, erros.size());
        assertTrue(erros.contains("Erro 1"));
        assertTrue(erros.contains("Erro 2"));
    }

    @Test
    void deveRetornarNuloQuandoObjetoForValido() {
        assertNull(Validador.naoNulo("ABC", MSG_ERRO));
    }

    @Test
    void deveRetornarErroQuandoObjetoForNulo() {
        assertEquals(Validador.naoNulo(null, MSG_ERRO), MSG_ERRO);
    }

    @Test
    void deveRetornarNuloQuandoValorForValido() {
        assertNull(Validador.naoVazio("ABC", MSG_ERRO));
    }

    @Test
    void deveRetornarErroQuandoValorForVazio() {
        assertEquals(Validador.naoVazio("", MSG_ERRO), MSG_ERRO);
        assertEquals(Validador.naoVazio("   ", MSG_ERRO), MSG_ERRO);
    }

    @Test
    void deveRetornarErroQuandoValorForNulo() {
        assertEquals(Validador.naoVazio(null, MSG_ERRO), MSG_ERRO);
    }
}