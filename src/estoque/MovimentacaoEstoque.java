package estoque;

import java.util.ArrayList;
import java.util.HashMap;
import produto.Produto;

public class MovimentacaoEstoque implements OperacaoEstoque {
    private HashMap<Integer, Integer> produtosArmazenados = new HashMap<>();
    private ArrayList<Produto> produtos = new ArrayList<>();

    public MovimentacaoEstoque() {
    }

    public MovimentacaoEstoque(ArrayList<Produto> lista) {
        if (lista == null) {
            return;
        }
        for (Produto produto : lista) {
            addProduto(produto);
        }
    }

    // Quantidades
    public int getQuantidadeById(int idProduto) {
        if (!produtosArmazenados.containsKey(idProduto)){
            throw new IllegalArgumentException("O id informado não pertence a nenhum produto.");
        }
        return produtosArmazenados.get(idProduto);
    }

    public void addQuantidadeById(int idProduto, int quantidade) {
        if (!produtosArmazenados.containsKey(idProduto)){
            throw new IllegalArgumentException("O id informado não pertence a nenhum produto.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser menor que 0.");
        }

        Integer quantidadeArmazenada = produtosArmazenados.get(idProduto);
        quantidadeArmazenada = quantidadeArmazenada + quantidade;
        produtosArmazenados.replace(idProduto, quantidadeArmazenada);
    }

    public void removeQuantidadeById(int idProduto, int quantidade) {
        if (!produtosArmazenados.containsKey(idProduto)){
            throw new IllegalArgumentException("O id informado não pertence a nenhum produto.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser menor que 0.");
        }

        Integer quantidadeArmazenada = produtosArmazenados.get(idProduto);
        if (quantidade > quantidadeArmazenada) {
            throw new IllegalArgumentException("A quantidade não pode ser maior do que a armazenada.");
        }

        quantidadeArmazenada = quantidadeArmazenada - quantidade;
        produtosArmazenados.replace(idProduto, quantidadeArmazenada);
    }
    
    // Adicionar produto
    public void addProduto(Produto produto) {
        if (produtosArmazenados.containsKey(produto.getId())){
            throw new IllegalArgumentException("O id informado já pertence a um produto.");
        }
        produtosArmazenados.put(produto.getId(), 0);
        produtos.add(produto);
    }
    
    // Busca de produtos
    public ArrayList<Produto> getProdutosByName(String name) {
        ArrayList<Produto> produtosCompativeis = new ArrayList<>();
        for (Produto produto : produtos) {
            if (produto.getNome().contains(name)) {
                produtosCompativeis.add(produto);
            }
        }

        return produtosCompativeis;
    }
    
    public Produto getProdutoById(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        throw new IllegalArgumentException("O id informado não pertence a nenhum produto.");
    }
}