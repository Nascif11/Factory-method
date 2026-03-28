package com.example.FactoryMethod;

public class PagamentoCartao implements Pagamento {
    @Override
    public String processar() {
        return "Pagamento com Cartão processado com sucesso";
    }

    @Override
    public String reverter() {
        return "Pagamento com Cartão revertido";
    }
}