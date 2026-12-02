package pagamento;

public class PagamentoPix implements FormaPagamento {

    private static final double PERCENTUAL_DESCONTO = 0.05; // 5%

    public PagamentoPix() {
    }


    public double calcularTotal(double valorVenda) {
        validarValor(valorVenda);
        return valorVenda * (1 - PERCENTUAL_DESCONTO);
    }


    public String getDescricao() {
        return "Pix (5% de desconto)";
    }

    private void validarValor(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor da venda não pode ser negativo.");
        }
    }
}