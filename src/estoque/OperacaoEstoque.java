package estoque;

import java.util.ArrayList;
import produto.Produto;

public interface OperacaoEstoque {
    // Quantidades
    abstract int getQuantidadeById(int idProduto);
    abstract void addQuantidadeById(int idProduto, int quantidade);
    abstract void removeQuantidadeById(int idProduto, int quantidade);
    
    // Adicionar produto
    abstract void addProduto(Produto produto);
    
    // Busca de produtos
    abstract ArrayList<Produto> getProdutosByName(String name);
    abstract Produto getProdutoById(int id);
}