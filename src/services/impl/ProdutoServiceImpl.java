package services.impl;

import entities.Produto;
import seed.ProdutoSeed;
import services.ProdutoService;

import java.text.Normalizer;
import java.util.*;

public class ProdutoServiceImpl implements ProdutoService {

    private final Map<String, List<Produto>> catalogo = ProdutoSeed.produtos;

    private static String normalizar(String categoria) {
        return categoria == null ? "" : categoria.trim().toUpperCase();
    }

    private List<Produto> buscarCategoria(String categoria) {
        List<Produto> lista = catalogo.get(normalizar(categoria));
        if (lista == null) {
            throw new IllegalArgumentException("Categoria não encontrada: " + categoria);
        }
        return lista;
    }

    private Optional<Produto> buscarPorNome(List<Produto> lista, String nome) {
        String procurado = nome == null ? "" : nome.trim();
        return lista.stream().filter(p -> p.getNome().equalsIgnoreCase(procurado)).findFirst();
    }

    @Override
    public Produto consultarProduto(String categoria, String nome) {
        return buscarPorNome(buscarCategoria(categoria), nome)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + nome));
    }

    @Override
    public void adicionarProduto(String categoria, Produto produto) {
        if (produto.getNome() == null || produto.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do produto é obrigatório.");
        }
        if (produto.getPreco() < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }
        String chave = normalizar(categoria);
        if (chave.isEmpty()) {
            throw new IllegalArgumentException("Categoria é obrigatória.");
        }
        List<Produto> lista = catalogo.computeIfAbsent(chave, k -> new LinkedList<>());
        if (buscarPorNome(lista, produto.getNome()).isPresent()) {
            throw new IllegalArgumentException("Produto já cadastrado: " + produto.getNome());
        }
        produto.setNome(produto.getNome().trim());
        lista.add(produto);
    }

    @Override
    public Produto atualizarProduto(String categoria, String nome, Produto novo) {
        Produto produto = consultarProduto(categoria, nome);
        if (novo.getNome() == null || novo.getNome().isBlank() || novo.getPreco() < 0) {
            throw new IllegalArgumentException("Nome obrigatório e preço >= 0.");
        }
        produto.setNome(novo.getNome().trim());
        produto.setPreco(novo.getPreco());
        return produto;
    }

    @Override
    public List<String> listarCategorias() {
        return catalogo.keySet().stream().sorted().toList();
    }

    @Override
    public List<String> listarProdutosDaCategoria(String categoria) {
        return buscarCategoria(categoria).stream().map(Produto::getNome).toList();
    }

    private static String semAcento(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();
    }

    @Override
    public List<String> localizarProdutos(String termo) {
        String t = termo == null ? "" : semAcento(termo.trim());
        List<String> achados = new LinkedList<>();
        for (String categoria : listarCategorias()) {
            for (Produto p : catalogo.get(categoria)) {
                if (semAcento(p.getNome()).contains(t)) {
                    achados.add(categoria + ": " + p);
                }
            }
        }
        return achados;
    }
}
