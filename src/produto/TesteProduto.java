package produto;

import java.time.LocalDate;

public class TesteProduto {

    public static void main(String[] args) {
        Produto[] produtos = new Produto[4];

        produtos[0] = new ProdutoSemValidade(1, "Arroz", 6.50);
        produtos[1] = new ProdutoSemValidade("Acucar", 4.20);
        produtos[2] = new ProdutoComValidade(2, "Leite", 4.90, LocalDate.of(2026, 12, 15));
        produtos[3] = new ProdutoRefrigerado(3, "Iogurte", 3.40, LocalDate.of(2026, 12, 8), 4);

        for (int i = 0; i < produtos.length; i++) {
            produtos[i].exibirInformacoes();
            System.out.println();
        }
    }
}
