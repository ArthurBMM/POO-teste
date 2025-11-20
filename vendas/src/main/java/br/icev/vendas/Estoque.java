package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import br.icev.vendas.excecoes.SemEstoqueException;

import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;

public class Estoque {

    private Map<String, Integer> estoque = new HashMap<>();

    public void adicionarEstoque(String codigo, int quantidade) throws QuantidadeInvalidaException {
        if(quantidade <=0){
            throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero");
        }
        int quantidadeAtual = estoque.getOrDefault(quantidade, 0);
        estoque.put(codigo,quantidadeAtual + quantidade);
    }

    public int getDisponivel(String codigo) {
        return estoque.getOrDefault(codigo,0);
    }

    public void reservar(String codigo, int quantidade)
            throws SemEstoqueException, QuantidadeInvalidaException {
        if(quantidade <=0){
            throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero");
        }

        int disponivel = getDisponivel(codigo);
        if (quantidade > disponivel){
            throw new SemEstoqueException("Estoque insuficiente para o código: " + codigo);
        }
        estoque.put(codigo, disponivel-quantidade);
    }
}
