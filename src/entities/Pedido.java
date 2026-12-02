package entities;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final List<Produto> produtos = new ArrayList<>();

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public String gerarNota() {
        String nota = "Nome | Preço | Quantidade \n--------------------------";
        for (Produto produto : produtos) {
            nota += "\n" + produto.getNome() + " | " +
                    "R$ " + produto.getPreco() + " | " +
                    produto.getQuantidade() +
                    "\n --------------------------";
        }
        nota += "\n Valor total: R$ " + String.format("%.2f", valorTotal()) +
                "\n Total de itens: " + produtos.toArray().length + "\n --------------------------";
        return nota;
    }

    public Double valorTotal() {
        double valorTotal = 0.0;
        for (Produto produto : produtos) {
            valorTotal += produto.getPreco() * produto.getQuantidade();
        }
        return valorTotal;
    }
}
