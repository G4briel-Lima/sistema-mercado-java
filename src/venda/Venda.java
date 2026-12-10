package venda;

import estoque.Estoque;
import estoque.OperacaoEstoque;
import cliente.Cliente;
import pagamento.FormaPagamento;
import produto.Produto;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Venda {

    private final Cliente cliente;
    private final FormaPagamento formaPagamento;
    private final List<ItemVenda> itens = new ArrayList<>();
    private boolean finalizada = false;

    public Venda(Cliente cliente, FormaPagamento formaPagamento) {
        this.cliente = cliente;
        this.formaPagamento = formaPagamento;
    }

    public void adicionarItem(Produto produto) {
        adicionarItem(produto, 1);
    }

    public void adicionarItem(Produto produto, int quantidade) {
        itens.add(new ItemVenda(produto, quantidade));
    }

    public double getTotal() {
        double soma = 0;
        for (ItemVenda item : itens) {
            soma += item.getSubtotal();
        }
        return formaPagamento.calcularTotal(soma);
    }

    public void finalizar() {
        finalizar(Estoque.getEstoque().getMovimentacao());
    }

    public void finalizar(OperacaoEstoque estoque) {
        if (finalizada) {
            throw new IllegalStateException("Venda ja foi finalizada");
        }
        if (itens.isEmpty()) {
            throw new IllegalStateException("Venda sem itens");
        }

        // soma as quantidades por produto caso o mesmo produto apareça em mais de um item
        Map<Integer, Integer> necessario = new HashMap<>();
        for (ItemVenda item : itens) {
            int id = item.getProduto().getId();
            necessario.merge(id, item.getQuantidade(), Integer::sum);
        }

        // confere tudo antes de mexer no estoque
        for (Map.Entry<Integer, Integer> entrada : necessario.entrySet()) {
            int disponivel = estoque.getQuantidadeById(entrada.getKey());
            if (entrada.getValue() > disponivel) {
                throw new IllegalStateException("Estoque insuficiente para o produto id " + entrada.getKey());
            }
        }

        // 2. Dá baixa
        for (Map.Entry<Integer, Integer> entrada : necessario.entrySet()) {
            estoque.removeQuantidadeById(entrada.getKey(), entrada.getValue());
        }

        finalizada = true;
    }
}
