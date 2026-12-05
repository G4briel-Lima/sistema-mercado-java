package produto;

public class ProdutoSemValidade extends Produto {

    public ProdutoSemValidade(String nome, double preco) {
        super(nome, preco);
    }

    public ProdutoSemValidade(int id, String nome, double preco) {
        super(id, nome, preco);
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Produto sem validade");
        exibirDadosComuns();
    }
}
