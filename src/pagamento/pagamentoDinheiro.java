package pagamento;

public class pagamentoDinheiro implements FormaPagamento {

    private final double valorRecebido;

    // Construtor sobrecarregado: sem valor informado
    public pagamentoDinheiro() {
        this(0);
    }

    // Construtor sobrecarregado: com o valor entregue pelo cliente
    public pagamentoDinheiro(double valorRecebido) {
        if (valorRecebido < 0) {
            throw new IllegalArgumentException("O valor recebido não pode ser negativo.");
        }
        this.valorRecebido = valorRecebido;
    }

    public double getValorRecebido() {
        return valorRecebido;
    }


    public double calcularTotal(double valorVenda) {
        validarValor(valorVenda);
        return valorVenda; // sem taxa nem desconto
    }

    public double calcularTroco(double valorVenda) {
        if (valorRecebido < valorVenda) {
            throw new IllegalStateException("Valor recebido insuficiente.");
        }
        return valorRecebido - valorVenda;
    }


    public String getDescricao() {
        return "Dinheiro";
    }

    private void validarValor(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor da venda não pode ser negativo.");
        }
    }
}
