package produto;

import java.util.ArrayList;

public class CadastroProduto {

    private ArrayList<Produto> produtos;

    public CadastroProduto() {
        produtos = new ArrayList<>();
    }

    public void cadastrar(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto nao pode ser nulo");
        }
        if (produto.getId() == 0) {
            produto.setId(proximoId());
        }
        if (buscarPorId(produto.getId()) != null) {
            throw new IllegalArgumentException("Ja existe um produto com esse id");
        }
        produtos.add(produto);
    }

    public void listar() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado");
            return;
        }
        for (int i = 0; i < produtos.size(); i++) {
            produtos.get(i).exibirInformacoes();
            System.out.println();
        }
    }

    public Produto buscarPorId(int id) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() == id) {
                return produtos.get(i);
            }
        }
        return null;
    }

    public ArrayList<Produto> buscarPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio");
        }
        ArrayList<Produto> encontrados = new ArrayList<>();
        String busca = nome.trim().toLowerCase();
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getNome().toLowerCase().contains(busca)) {
                encontrados.add(produtos.get(i));
            }
        }
        return encontrados;
    }

    private int proximoId() {
        int maior = 0;
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getId() > maior) {
                maior = produtos.get(i).getId();
            }
        }
        return maior + 1;
    }
}
