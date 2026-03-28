package com.example.FactoryMethod;

public class PagamentoBoleto implements Pagamento {
    @Override
    public String processar() {
        return "Boleto gerado e enviado para pagamento";
    }

    @Override
    public String reverter() {
        return "Boleto cancelado";
    }
}