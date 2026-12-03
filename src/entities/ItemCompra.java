package entities;

public record ItemCompra(String nome, double precoPago, double quantidade) {
    public double subtotal() {
        return precoPago * quantidade;
    }
}
