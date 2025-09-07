package org.exo.sn.service;

import io.vavr.Function1;
import org.exo.sn.model.Produit;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.*;

public class serviceProd {
    public static String getCategoryProdMostExpensive() {
        return curryFierFunction.apply(getListProd());
    }
    private static List<Produit> getListProd() {
        return List.of(
                new Produit("Banane", 1.20, "Fruits"),
                new Produit("Pomme", 0.80, "Fruits"),
                new Produit("Orange", 1.10, "Fruits"),
                new Produit("Carotte", 0.50, "Légumes"),
                new Produit("Tomate", 0.90, "Légumes"),
                new Produit("Brocoli", 1.00, "Légumes"),
                new Produit("Poulet", 5.00, "Viande"),
                new Produit("Bœuf", 7.50, "Viande"),
                new Produit("Lait", 1.30, "Produits laitiers"),
                new Produit("Yaourt", 0.90, "Produits laitiers")
        );
    }

    Map<String, Double> getSumProductByCategory(List<Produit> produitList) {
       return  listMapFunction1.apply(produitList);
    }
    static Function<List<Produit>, Map<String, Double>> listMapFunction = produitList -> produitList.stream()
           .collect(Collectors.groupingBy(
                   Produit::categorie,
                   summingDouble(Produit::prix)
           ));
 static Consumer<Map<String, Double>> afficherResult = map -> {
     map.forEach((k, v) -> System.out.println(k + " --> "+ v + " €"));
 };
    Function1<List<Produit>, Map<String, Double>> listMapFunction1 = produitList -> produitList.stream()
            .collect(
                    Collectors.groupingBy(Produit::categorie,
                            summingDouble(Produit::prix))
            );
    static Function<Map<String, Double>, String> stringDoubleFunction = map -> map.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(e -> String.format("Categorie %s", e.getKey()))
            .orElse("Aucun Produit Trouvé");
    static Function<List<Produit>, String> curryFierFunction = listMapFunction.andThen(stringDoubleFunction);

    public static void main(String[] args) {
        String cat = getCategoryProdMostExpensive();
        System.out.println(cat);
        System.out.println("------------------ Les depenses par catégori de produit-----------------");
        afficherResult.accept(listMapFunction.apply(getListProd()));

    }
}
