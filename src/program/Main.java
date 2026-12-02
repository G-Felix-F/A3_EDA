package program;

import entities.Pedido;
import entities.Produto;
import services.ProdutoService;
import services.impl.ProdutoServiceImpl;

import java.util.Scanner;

public class Main {
    static final ProdutoService produtoService = new ProdutoServiceImpl();
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        Integer escolha;
        do {
            escolha = 0;
            System.out.println("1 - Cadastrar novo produto \n2 - Consultar produto \n3 - Atualizar produto \n4 - Realizar compra \n0 - Sair");
            escolha = sc.nextInt();
            switch (escolha) {
                case 1:
                    cadastrarProduto();
                    break;
                case 2:
                    System.out.println(consultarProduto());
                    break;
                case 3:
                    System.out.println(atualizarProduto());
                    break;
                case 4:
                    comprar();
                    break;
            }
        } while (!escolha.equals(0));
    }

    static void cadastrarProduto() {
        System.out.println("Categorias: "  + produtoService.listarCategorias());
        System.out.print("Nome da categoria: ");
        String categoria = sc.next().toUpperCase();
        System.out.print("Nome do produto: ");
        String nome = sc.next().trim();
        System.out.print("Preço do produto: R$");
        double preco = sc.nextDouble();
        System.out.print("Quantidade do produto: ");
        double quantidade = sc.nextDouble();
        produtoService.adicionarProduto(categoria, new Produto(nome, preco, quantidade));
    }

    static Produto consultarProduto() {
        System.out.println("Categorias: " + produtoService.listarCategorias());
        System.out.print("Nome da categoria: ");
        String categoria = sc.next().trim().toUpperCase();
        System.out.println(produtoService.listarProdutosDaCategoria(categoria));
        System.out.print("Nome do produto: ");
        String nome = sc.next();
        return produtoService.consultarProduto(categoria, nome);
    }

    static Produto atualizarProduto() {
        System.out.println("Categorias: " + produtoService.listarCategorias());
        System.out.print("Nome da categoria: ");
        String categoria = sc.next();
        System.out.println(produtoService.listarProdutosDaCategoria(categoria));
        System.out.print("Nome do produto: ");
        String nome = sc.next();
        System.out.print("Novo nome do produto: ");
        String novoNome = sc.next();
        System.out.print("Novo preço do produto: R$");
        double novoPreco = sc.nextDouble();
        System.out.print("Nova quantidade do produto: ");
        double novaQuantidade = sc.nextDouble();
        return produtoService.atualizarProduto(categoria, nome, new Produto(novoNome, novoPreco, novaQuantidade));
    }

    static void comprar() {
        Pedido pedido = new Pedido();
        boolean isComprando = true;
        do {
            System.out.println(produtoService.listarCategorias());
            System.out.print("Nome da categoria: ");
            String categoria = sc.next().trim().toUpperCase();
            System.out.println(produtoService.listarProdutosDaCategoria(categoria));
            System.out.print("Nome do produto: ");
            String nome = sc.next();
            System.out.print("Quantidade do produto: ");
            double quantidade = sc.nextDouble();
            Produto produtoEncontrado = produtoService.consultarProduto(categoria, nome);
            produtoEncontrado.setQuantidade(quantidade);
            pedido.adicionarProduto(produtoEncontrado);
            System.out.println("Continuar compra? [S/N]");
            String comprando = sc.next().trim();
            if (!comprando.equalsIgnoreCase("S")) {
                isComprando = false;
            }
        } while (isComprando);
        System.out.println(pedido.gerarNota());
    }
}