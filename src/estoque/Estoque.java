package estoque;

import java.util.ArrayList;
import java.util.Objects;
import produto.Produto;

public final class Estoque {
    private static Estoque instancia;
    private static MovimentacaoEstoque movimentacao;

    public static Estoque getEstoque() {
        if(Objects.isNull(instancia)) {
            instancia = new Estoque();
        }
        return instancia;
    }

    public static Estoque getEstoque(ArrayList<Produto> produtos) {
        if(Objects.isNull(instancia)) {
            instancia = new Estoque(produtos);
        }
        return instancia;
    }

    private Estoque(ArrayList<Produto> produtos) {
        movimentacao = new MovimentacaoEstoque(produtos);
    }

    private Estoque() {
        movimentacao = new MovimentacaoEstoque();
    }

    public MovimentacaoEstoque getMovimentacao() {
        return movimentacao;
    }

}