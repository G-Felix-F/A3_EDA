package services;

import entities.ItemCompra;
import entities.ItemLista;

import java.util.List;

public interface ListaComprasService {

    void adicionarItem(String categoria, String nome, double quantidade);
    List<ItemLista> listarItens();

    ItemLista registrarCompra(String nome, double quantidade, double precoPago);
    List<ItemCompra> comprarTodosPendentes();

    List<ItemLista> listarComprados();
    List<ItemLista> listarPendentes();
    double valorEstimadoTotal();
    double valorGastoTotal();
    double valorPendenteEstimado();
}
