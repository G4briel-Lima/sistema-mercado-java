package produto;

import java.time.LocalDate;

public class ProdutoComValidade extends Produto {

    private LocalDate dataValidade;

    public ProdutoComValidade(int id, String nome, double preco) {
        this(id, nome, preco, null);
    }

    public ProdutoComValidade(String nome, double preco, LocalDate dataValidade) {
        this(0, nome, preco, dataValidade);
    }

    public ProdutoComValidade(int id, String nome, double preco, LocalDate dataValidade) {
        super(id, nome, preco);
        this.dataValidade = dataValidade;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Produto com validade");
        exibirDadosComuns();
        exibirValidade();
    }

    protected void exibirValidade() {
        if (dataValidade == null) {
            System.out.println("Data de validade: nao informada");
        } else {
            System.out.println("Data de validade: " + dataValidade.getDayOfMonth()
                    + "/" + dataValidade.getMonthValue() + "/" + dataValidade.getYear());
        }
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }
}
