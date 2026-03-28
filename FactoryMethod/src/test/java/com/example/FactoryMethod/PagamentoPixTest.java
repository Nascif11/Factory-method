package com.example.FactoryMethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PagamentoPixTest {

    @Test
    void deveProcessarPagamentoPix() {
        Pagamento pagamento = PagamentoFactory.obterPagamento("Pix");
        assertEquals("Pagamento com Pix processado instantaneamente", pagamento.processar());
    }

    @Test
    void deveReverterlPagamentoPix() {
        Pagamento pagamento = PagamentoFactory.obterPagamento("Pix");
        assertEquals("Pagamento com Pix revertido", pagamento.reverter());
    }
}