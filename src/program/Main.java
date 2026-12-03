package program;

import entities.ItemCompra;
import entities.ItemLista;
import entities.Pedido;
import services.ListaComprasService;
import services.ProdutoService;
import services.impl.ListaComprasServiceImpl;
import services.impl.ProdutoServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {
    static final ProdutoService produtoService = new ProdutoServiceImpl();
    static final ListaComprasService lista = new ListaComprasServiceImpl(produtoService);
    static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int escolha;
        do {
            System.out.println("\n--- CATÁLOGO DO SUPERMERCADO ---"
                    + "\n1 - Cadastrar novo produto"
                    + "\n2 - Consultar produto"
                    + "\n3 - Atualizar produto"
                    + "\n--- LISTA DE COMPRAS ---"
                    + "\n4 - Adicionar item à lista"
                    + "\n5 - Ver lista de compras"
                    + "\n6 - Realizar compra (total ou parcial)"
                    + "\n7 - Comprar tudo que está pendente na lista"
                    + "\n8 - Relatório (comprados, pendentes e valores)"
                    + "\n0 - Sair");
            escolha = lerInt("Opção: ");
            try {
                switch (escolha) {
                    case 1 -> cadastrarProduto();
                    case 2 -> consultarProduto();
                    case 3 -> atualizarProduto();
                    case 4 -> adicionarItem();
                    case 5 -> verLista();
                    case 6 -> comprar();
                    case 7 -> comprarTudo();
                    case 8 -> relatorio();
                    case 0 -> System.out.println("Até logo!");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (escolha != 0);
    }

    static String lerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static double lerDouble(String msg) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(msg).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Número inválido, tente novamente.");
            }
        }
    }

    static double lerDouble(String msg, double padrao) {
        while (true) {
            String texto = lerTexto(msg);
            if (texto.isEmpty()) return padrao;
            try {
                return Double.parseDouble(texto.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Número inválido, tente novamente.");
            }
        }
    }

    static int lerInt(String msg) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(msg));
            } catch (NumberFormatException e) {
                System.out.println("Número inválido, tente novamente.");
            }
        }
    }

    static String escolherCategoria() {
        System.out.println("Categorias: " + produtoService.listarCategorias());
        return lerTexto("Nome da categoria: ");
    }

    static void cadastrarProduto() {
        String categoria = escolherCategoria();
        String nome = lerTexto("Nome do produto: ");
        double preco = lerDouble("Preço do produto: R$");
        produtoService.adicionarProduto(categoria, new entities.Produto(nome, preco));
        System.out.println("Produto cadastrado no catálogo.");
    }

    static void consultarProduto() {
        String termo = lerTexto("Buscar produto (parte do nome, Enter para escolher por categoria): ");
        if (termo.isEmpty()) {
            String categoria = escolherCategoria();
            System.out.println(produtoService.listarProdutosDaCategoria(categoria));
            System.out.println(produtoService.consultarProduto(categoria, lerTexto("Nome do produto: ")));
            return;
        }
        List<String> achados = produtoService.localizarProdutos(termo);
        if (achados.isEmpty()) System.out.println("Nenhum produto encontrado.");
        achados.forEach(System.out::println);
    }

    static void atualizarProduto() {
        String categoria = escolherCategoria();
        System.out.println(produtoService.listarProdutosDaCategoria(categoria));
        String nome = lerTexto("Nome do produto: ");
        String novoNome = lerTexto("Novo nome do produto: ");
        double novoPreco = lerDouble("Novo preço: R$");
        System.out.println(produtoService.atualizarProduto(categoria, nome, new entities.Produto(novoNome, novoPreco)));
    }

    static void adicionarItem() {
        String categoria = escolherCategoria();
        System.out.println(produtoService.listarProdutosDaCategoria(categoria));
        String nome = lerTexto("Nome do produto: ");
        double quantidade = lerDouble("Quantidade: ");
        lista.adicionarItem(categoria, nome, quantidade);
        System.out.println("Item adicionado à lista.");
    }

    static void verLista() {
        List<ItemLista> itens = lista.listarItens();
        if (itens.isEmpty()) System.out.println("A lista de compras está vazia.");
        itens.forEach(System.out::println);
    }

    static void comprar() {
        if (lista.listarPendentes().isEmpty()) {
            System.out.println("Não há itens pendentes na lista.");
            return;
        }
        Pedido pedido = new Pedido();
        boolean comprando = true;
        while (comprando) {
            try {
                System.out.println("Pendentes:");
                lista.listarPendentes().forEach(i -> System.out.printf("  %s: faltam %.2f (estimado R$ %.2f)%n",
                        i.getNome(), i.getQuantidadePendente(), i.getPrecoEstimado()));
                String nome = lerTexto("Nome do item: ");
                double quantidade = lerDouble("Quantidade comprada: ");
                double estimado = lista.listarItens().stream()
                        .filter(i -> i.getNome().equalsIgnoreCase(nome)).mapToDouble(ItemLista::getPrecoEstimado)
                        .findFirst().orElse(0.0);
                double precoPago = lerDouble("Preço pago por unidade (Enter = estimado): R$", estimado);
                ItemLista item = lista.registrarCompra(nome, quantidade, precoPago);
                pedido.adicionarItem(new ItemCompra(item.getNome(), precoPago, quantidade));
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
            comprando = !lista.listarPendentes().isEmpty()
                    && lerTexto("Continuar compra? [S/N] ").equalsIgnoreCase("S");
        }
        mostrarNota(pedido);
    }

    static void comprarTudo() {
        if (lista.listarPendentes().isEmpty()) {
            System.out.println("Não há itens pendentes na lista.");
            return;
        }
        if (!lerTexto("Comprar todos os itens pendentes da lista pelo preço estimado? [S/N] ").equalsIgnoreCase("S")) {
            return;
        }
        Pedido pedido = new Pedido();
        lista.comprarTodosPendentes().forEach(pedido::adicionarItem);
        mostrarNota(pedido);
    }

    static void mostrarNota(Pedido pedido) {
        System.out.println(pedido.isVazio() ? "Nenhum item comprado." : pedido.gerarNota());
    }

    static void relatorio() {
        System.out.println("\n=== COMPRADOS ===");
        List<ItemLista> comprados = lista.listarComprados();
        if (comprados.isEmpty()) System.out.println("(nenhum)");
        for (ItemLista i : comprados) {
            System.out.printf("%s: %.2f de %.2f | gasto R$ %.2f%n",
                    i.getNome(), i.getQuantidadeComprada(), i.getQuantidade(), i.getValorGasto());
        }

        System.out.println("\n=== PENDENTES ===");
        List<ItemLista> pendentes = lista.listarPendentes();
        if (pendentes.isEmpty()) System.out.println("(nenhum)");
        for (ItemLista i : pendentes) {
            System.out.printf("%s: faltam %.2f | estimado R$ %.2f%n",
                    i.getNome(), i.getQuantidadePendente(), i.getValorPendenteEstimado());
        }

        System.out.println("\n=== VALORES ===");
        System.out.printf("Estimado total da lista: R$ %.2f%n", lista.valorEstimadoTotal());
        System.out.printf("Gasto até agora:         R$ %.2f%n", lista.valorGastoTotal());
        System.out.printf("Estimado dos pendentes:  R$ %.2f%n", lista.valorPendenteEstimado());
    }
}
