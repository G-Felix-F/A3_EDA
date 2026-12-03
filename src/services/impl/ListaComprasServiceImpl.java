package services.impl;

import entities.ItemCompra;
import entities.ItemLista;
import entities.Produto;
import services.ListaComprasService;
import services.ProdutoService;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class ListaComprasServiceImpl implements ListaComprasService {

    private final ProdutoService catalogo;
    private final List<ItemLista> itens = new LinkedList<>();

    public ListaComprasServiceImpl(ProdutoService catalogo) {
        this.catalogo = catalogo;
    }

    private Optional<ItemLista> buscarItem(String nome) {
        String procurado = nome == null ? "" : nome.trim();
        return itens.stream().filter(i -> i.getNome().equalsIgnoreCase(procurado)).findFirst();
    }

    @Override
    public void adicionarItem(String categoria, String nome, double quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
        Produto produto = catalogo.consultarProduto(categoria, nome);
        Optional<ItemLista> existente = itens.stream().filter(i -> i.getProduto() == produto).findFirst();
        if (existente.isPresent()) {
            existente.get().adicionarQuantidade(quantidade);
        } else {
            itens.add(new ItemLista(produto, quantidade));
        }
    }

    @Override
    public List<ItemLista> listarItens() {
        return List.copyOf(itens);
    }

    @Override
    public ItemLista registrarCompra(String nome, double quantidade, double precoPago) {
        if (quantidade <= 0 || precoPago < 0) {
            throw new IllegalArgumentException("Quantidade deve ser > 0 e preço pago >= 0.");
        }
        ItemLista item = buscarItem(nome)
                .orElseThrow(() -> new IllegalArgumentException("Item não está na lista de compras: " + nome));
        if (quantidade - item.getQuantidadePendente() > 1e-9) {
            throw new IllegalArgumentException(String.format(
                    "Quantidade maior que a pendente (%.2f).", item.getQuantidadePendente()));
        }
        item.registrarCompra(quantidade, precoPago);
        return item;
    }

    @Override
    public List<ItemCompra> comprarTodosPendentes() {
        List<ItemCompra> comprados = new LinkedList<>();
        for (ItemLista item : itens) {
            if (item.isPendente()) {
                double qtd = item.getQuantidadePendente();
                item.registrarCompra(qtd, item.getPrecoEstimado());
                comprados.add(new ItemCompra(item.getNome(), item.getPrecoEstimado(), qtd));
            }
        }
        return comprados;
    }

    @Override
    public List<ItemLista> listarComprados() {
        return itens.stream().filter(ItemLista::isComprado).toList();
    }

    @Override
    public List<ItemLista> listarPendentes() {
        return itens.stream().filter(ItemLista::isPendente).toList();
    }

    @Override
    public double valorEstimadoTotal() {
        return itens.stream().mapToDouble(ItemLista::getValorEstimado).sum();
    }

    @Override
    public double valorGastoTotal() {
        return itens.stream().mapToDouble(ItemLista::getValorGasto).sum();
    }

    @Override
    public double valorPendenteEstimado() {
        return itens.stream().mapToDouble(ItemLista::getValorPendenteEstimado).sum();
    }
}
