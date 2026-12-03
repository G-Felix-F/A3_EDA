package seed;

import entities.Produto;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class ProdutoSeed {

    public static final Map<String, List<Produto>> produtos = new HashMap<>(Map.ofEntries(
            Map.entry("CARNES", new LinkedList<>(List.of(
                    new Produto("Picanha", 79.99),
                    new Produto("Maminha", 59.99)
            ))),
            Map.entry("HORTIFRUTI", new LinkedList<>(List.of(
                    new Produto("Banana", 5.99),
                    new Produto("Maçã", 8.99)
            ))),
            Map.entry("GRAOS", new LinkedList<>(List.of(
                    new Produto("Arroz", 25.99),
                    new Produto("Feijão", 8.99)
            ))),
            Map.entry("FRIOS", new LinkedList<>(List.of(
                    new Produto("Presunto", 12.99),
                    new Produto("Queijo Mussarela", 39.99)
            ))),
            Map.entry("PADARIA", new LinkedList<>(List.of(
                    new Produto("Pão Francês", 15.99),
                    new Produto("Pão de Forma", 9.99)
            )))
    ));
}
