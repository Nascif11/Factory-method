package com.example.FactoryMethod;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoCartaoTest {

    @Test
    void deveProcessarPagamentoCartao() {
        Pagamento pagamento = PagamentoFactory.obterPagamento("Cartao");
        assertEquals("Pagamento com Cartão processado com sucesso", pagamento.processar());
    }

    @Test
    void deveReverterlPagamentoCartao() {
        Pagamento pagamento = PagamentoFactory.obterPagamento("Cartao");
        assertEquals("Pagamento com Cartão revertido", pagamento.reverter());
    }
}