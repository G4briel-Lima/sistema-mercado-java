package pagamento;

public interface FormaPagamento {

    double calcularTotal(double valorVendas);


    String getDescricao();
}