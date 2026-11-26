package pagamento;

public class pagamentoCartao implements FormaPagamento {

    public enum TipoCartao {
        DEBITO(0.00),
        CREDITO(0.03); // 3% de taxa

        private final double taxa;

        TipoCartao(double taxa) {
            this.taxa = taxa;
        }

        public double getTaxa() {
            return taxa;
        }
    }

    private final TipoCartao tipo;
    private final int parcelas;

    // Construtor sobrecarregado à vista
    public pagamentoCartao(TipoCartao tipo) {
        this(tipo, 1);
    }

    // Construtor sobrecarregado com número de parcelas
    public pagamentoCartao(TipoCartao tipo, int parcelas) {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo de cartão é obrigatório.");
        }
        if (parcelas < 1) {
            throw new IllegalArgumentException("O número de parcelas deve ser pelo menos 1.");
        }
        this.tipo = tipo;
        this.parcelas = parcelas;
    }

    public TipoCartao getTipo() {
        return tipo;
    }

    public int getParcelas() {
        return parcelas;
    }


    public double calcularTotal(double valorVenda) {
        validarValor(valorVenda);
        return valorVenda * (1 + tipo.getTaxa());
    }

    public double calcularValorParcela(double valorVenda) {
        return calcularTotal(valorVenda) / parcelas;
    }


    public String getDescricao() {
        return "Cartão " + tipo.name().toLowerCase() + " em " + parcelas + "x";
    }

    private void validarValor(double valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor da venda não pode ser negativo.");
        }
    }
}