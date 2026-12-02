package seed;

import entities.Produto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProdutoSeed {

    public static Map<String, List<Produto>> produtos = new HashMap<>(Map.ofEntries(
            Map.entry("CARNES", new ArrayList<>(List.of(
                    new Produto("Picanha", 79.99, 2.0),
                    new Produto("Maminha", 59.99, 1.5)
            ))),
            Map.entry("HORTIFRUTI", new ArrayList<>(List.of(
                    new Produto("Banana", 5.99, 1.0),
                    new Produto("Maçã", 8.99, 1.0)
            ))),
            Map.entry("GRAOS", new ArrayList<>(List.of(
                    new Produto("Arroz", 25.99, 5.0),
                    new Produto("Feijão", 8.99, 1.0)
            ))),
            Map.entry("FRIOS", new ArrayList<>(List.of(
                    new Produto("Presunto", 12.99, 0.5),
                    new Produto("Queijo Mussarela", 39.99, 1.0)
            ))),
            Map.entry("PADARIA", new ArrayList<>(List.of(
                    new Produto("Pão Francês", 15.99, 1.0),
                    new Produto("Pão de Forma", 9.99, 1.0)
            )))
    ));
}