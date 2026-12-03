package entities;

public class ItemLista {
    private static final double EPS = 1e-9;

    private final Produto produto;
    private double quantidade;          // quantidade planejada
    private double quantidadeComprada;  // quanto já foi comprado
    private double valorGasto;          // quanto já foi pago de fato

    public ItemLista(Produto produto, double quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() { return produto; }
    public String getNome() { return produto.getNome(); }
    public double getPrecoEstimado() { return produto.getPreco(); }

    public double getQuantidade() { return quantidade; }
    public void adicionarQuantidade(double qtd) { quantidade += qtd; }

    public double getQuantidadeComprada() { return quantidadeComprada; }
    public double getValorGasto() { return valorGasto; }

    public double getQuantidadePendente() {
        double pendente = quantidade - quantidadeComprada;
        return pendente < EPS ? 0.0 : pendente;
    }

    public double getValorEstimado() { return getPrecoEstimado() * quantidade; }
    public double getValorPendenteEstimado() { return getPrecoEstimado() * getQuantidadePendente(); }

    public boolean isComprado() { return quantidadeComprada > EPS; }
    public boolean isPendente() { return getQuantidadePendente() > EPS; }

    public void registrarCompra(double qtd, double precoPago) {
        quantidadeComprada += qtd;
        valorGasto += qtd * precoPago;
    }

    @Override
    public String toString() {
        return String.format("%s | estimado: R$ %.2f x %.2f | comprado: %.2f | pendente: %.2f | gasto: R$ %.2f",
                getNome(), getPrecoEstimado(), quantidade, quantidadeComprada, getQuantidadePendente(), valorGasto);
    }
}
