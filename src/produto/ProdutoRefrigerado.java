package produto;

import java.time.LocalDate;

public class ProdutoRefrigerado extends ProdutoComValidade {

    private double temperaturaArmazenamento;

    public ProdutoRefrigerado(int id, String nome, double preco) {
        this(id, nome, preco, null, 0);
    }

    public ProdutoRefrigerado(String nome, double preco, LocalDate dataValidade, double temperaturaArmazenamento) {
        this(0, nome, preco, dataValidade, temperaturaArmazenamento);
    }

    public ProdutoRefrigerado(int id, String nome, double preco, LocalDate dataValidade, double temperaturaArmazenamento) {
        super(id, nome, preco, dataValidade);
        setTemperaturaArmazenamento(temperaturaArmazenamento);
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Produto refrigerado");
        exibirDadosComuns();
        exibirValidade();
        System.out.println("Temperatura de armazenamento: " + temperaturaArmazenamento + " graus");
    }

    public double getTemperaturaArmazenamento() {
        return temperaturaArmazenamento;
    }

    public void setTemperaturaArmazenamento(double temperaturaArmazenamento) {
        if (temperaturaArmazenamento < 0 || temperaturaArmazenamento > 10) {
            throw new IllegalArgumentException("Temperatura deve ficar entre 0 e 10 graus");
        }
        this.temperaturaArmazenamento = temperaturaArmazenamento;
    }
}
