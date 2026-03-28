package com.example.FactoryMethod;

public class PagamentoFactory {
    public static Pagamento obterPagamento(String tipo) {
        Class classe = null;
        Object objeto = null;
        try {
            classe = Class.forName("com.example.FactoryMethod.Pagamento" + tipo);
            objeto = classe.newInstance();
        } catch (Exception ex) {
            throw new IllegalArgumentException("Tipo de pagamento inexistente");
        }
        if (!(objeto instanceof Pagamento)) {
            throw new IllegalArgumentException("Tipo de pagamento inválido");
        }
        return (Pagamento) objeto;
    }
}