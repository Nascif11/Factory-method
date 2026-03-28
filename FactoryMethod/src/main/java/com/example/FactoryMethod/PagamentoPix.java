package com.example.FactoryMethod;

public class PagamentoPix implements Pagamento {
    @Override
    public String processar() {
        return "Pagamento com Pix processado instantaneamente";
    }

    @Override
    public String reverter() {
        return "Pagamento com Pix revertido";
    }
}