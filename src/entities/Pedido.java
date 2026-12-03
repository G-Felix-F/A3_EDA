package entities;

import java.util.LinkedList;
import java.util.List;

/** Nota de uma sessão de compra. */
public class Pedido {
    private final List<ItemCompra> itens = new LinkedList<>();

    public List<ItemCompra> getItens() { return itens; }

    public boolean isVazio() { return itens.isEmpty(); }

    public void adicionarItem(ItemCompra item) { itens.add(item); }

    public String gerarNota() {
        String linha = "--------------------------";
        StringBuilder nota = new StringBuilder("Nome | Preço pago | Quantidade\n" + linha);
        for (ItemCompra item : itens) {
            nota.append(String.format("%n%s | R$ %.2f | %.2f%n%s",
                    item.nome(), item.precoPago(), item.quantidade(), linha));
        }
        nota.append(String.format("%nValor total: R$ %.2f%nTotal de itens: %d%n%s",
                valorTotal(), itens.size(), linha));
        return nota.toString();
    }

    public double valorTotal() {
        double total = 0.0;
        for (ItemCompra item : itens) {
            total += item.subtotal();
        }
        return total;
    }
}
