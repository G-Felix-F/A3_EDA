package services;

import entities.Produto;

import java.util.List;

public interface ProdutoService {

    Produto consultarProduto(String categoria, String nome);
    void adicionarProduto(String categoria, Produto produto);
    Produto atualizarProduto(String categoria, String nome, Produto produto);
    List<String> listarCategorias();
    List<String> listarProdutosDaCategoria(String categoria);
    List<String> localizarProdutos(String termo);
}
