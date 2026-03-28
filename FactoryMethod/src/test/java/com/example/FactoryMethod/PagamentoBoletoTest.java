package com.example.FactoryMethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoBoletoTest {

    @Test
    void deveProcessarPagamentoBoleto() {
        Pagamento pagamento = PagamentoFactory.obterPagamento("Boleto");
        assertEquals("Boleto gerado e enviado para pagamento", pagamento.processar());
    }

    @Test
    void deveCancelarPagamentoBoleto() {
        Pagamento pagamento = PagamentoFactory.obterPagamento("Boleto");
        assertEquals("Boleto cancelado", pagamento.reverter());
    }
}