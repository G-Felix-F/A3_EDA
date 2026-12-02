package services.impl;

import entities.Produto;
import seed.ProdutoSeed;
import services.ProdutoService;

import java.util.*;

public class ProdutoServiceImpl implements ProdutoService {

    Map<String, List<Produto>> produtos = ProdutoSeed.produtos;

    @Override
    public Produto consultarProduto(String categoria, String nome) {
        List<Produto> categoriaLocalizada = produtos.get(categoria);

        if (categoriaLocalizada == null) {
            throw new IllegalArgumentException("Categoria não encontrada: " + categoria);
        }

        return categoriaLocalizada.stream()
                .filter(p -> p.getNome().equals(nome))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + nome));
    }

    @Override
    public void adicionarProduto(String categoria, Produto produto) {
        List<Produto> categoriaLocalizada = produtos.get(categoria);

        if (categoriaLocalizada == null) {
            produtos.put(categoria, new ArrayList<>(List.of(produto)));
            return;
        }

        Optional<Produto> existente = categoriaLocalizada.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(produto.getNome()))
                .findFirst();

        if (existente.isPresent()) {
            Produto cadastrado = existente.get();
            cadastrado.setQuantidade(cadastrado.getQuantidade() + produto.getQuantidade());
        } else {
            categoriaLocalizada.add(produto);
        }
    }

    @Override
    public Produto atualizarProduto(String categoria, String nome, Produto produto) {
        Produto produtoLocalizado = consultarProduto(categoria, nome);
        produtoLocalizado.setNome(produto.getNome());
        produtoLocalizado.setPreco(produto.getPreco());
        produtoLocalizado.setQuantidade(produto.getQuantidade());
        return produtoLocalizado;
    }

    @Override
    public List<String> listarCategorias() {
        return produtos.keySet().stream().toList();
    }

    @Override
    public List<String> listarProdutosDaCategoria(String categoria) {
        return produtos.get(categoria).stream().map(Produto::getNome).toList();
    }
}
