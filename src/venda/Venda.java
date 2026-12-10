package venda;

import cliente.Cliente;
import pagamento.FormaPagamento;
import produto.Produto;

import java.util.ArrayList;
import java.util.List;

public class Venda {

    private final Cliente cliente;
    private final FormaPagamento formaPagamento;
    private final List<ItemVenda> itens = new ArrayList<>();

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
        return formaPagamento.calcularTotal(soma); // Strategy
    }
}
