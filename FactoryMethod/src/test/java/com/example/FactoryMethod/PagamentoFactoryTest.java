package com.example.FactoryMethod;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoFactoryTest {

    @Test
    void deveRetornarExcecaoParaTipoPagamentoInexistente() {
        try {
            Pagamento pagamento = PagamentoFactory.obterPagamento("Dinheiro");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Tipo de pagamento inexistente", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaTipoPagamentoInvalido() {
        try {
            Pagamento pagamento = PagamentoFactory.obterPagamento("Transferencia");
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Tipo de pagamento inválido", e.getMessage());
        }
    }
}