package estoque;

import java.util.ArrayList;
import produto.Produto;

public interface OperacaoEstoque {
    // Quantidades
    private int getQuantidadeById(int idProduto);
    private void addQuantidadeById(int idProduto, int quantidade);
    private void removeQuantidadeById(int idProduto, int quantidade);
    
    // Adicionar produto
    private void addProduto(Produto produto);
    
    // Busca de produtos
    private ArrayList<Produto> getProdutosByName(String name);
    private Produto getProdutoById(int id);
}