package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class Carrinho {

    Map<Produto, Integer> itens = new HashMap<>();

    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0){
            throw new QuantidadeInvalidaException("Quantidade não pode ser zero ou menor.");
        }
        int quantidadeAtual = itens.getOrDefault(produto, 0);
        itens.put(produto,quantidade+quantidadeAtual);
    }

    public BigDecimal getSubtotal() {
        BigDecimal soma = BigDecimal.ZERO;
        for (Map.Entry<Produto, Integer> entry : itens.entrySet()) {
            BigDecimal precoUnitario = entry.getKey().getPrecoUnitario();
            BigDecimal quantidade = BigDecimal.valueOf(entry.getValue());

            BigDecimal subtotal = precoUnitario.multiply(quantidade);
            soma = soma.add(subtotal);
        }
        return soma.setScale(2, RoundingMode.HALF_EVEN);
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) throws QuantidadeInvalidaException {

        BigDecimal subtotal = getSubtotal();
        BigDecimal totalComDescnto = politica.aplicar(subtotal);

        if (totalComDescnto.compareTo(BigDecimal.ZERO) < 0){
            return BigDecimal.ZERO.setScale(2);
        }

        return totalComDescnto.setScale(2, RoundingMode.HALF_EVEN);
    }

    public int getTotalItens() {
        int totalQuantidade = 0;
        for (int quantidade : itens.values()) {
            totalQuantidade += quantidade;
        }
        return totalQuantidade;
    }
}
