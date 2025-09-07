package org.exo.sn.service;

import io.vavr.collection.List;
import org.exo.sn.model.Produit;

import java.util.function.*;

public class ProduitPFService {

    public static final Double INCREASE = 0.2;
    public static void main(String[] args) {
        Function<Produit, Double> getPricePromo = produit -> {
            double reduction = produit.prix() * 0.10;
            return produit.prix() - reduction;
        };
        Produit telephone = new Produit("Smartphone X", 1000.0, "Électronique");
        double reduction = getPricePromo.apply(telephone);

        BiFunction<Produit, Double, Double> getPriceFinalAfterTaxe=
                (produit, aDouble) -> {
                  double priceTaxe = produit.prix() * aDouble;
                  return priceTaxe + produit.prix();
                };
        double taxe = getPriceFinalAfterTaxe.apply(telephone, 0.18);

        System.out.print("\nLa reduction est de : "+ reduction);
        System.out.print("\nLe prix avec taxe est de: "+ taxe);

        Consumer<Produit> getDetailProduit =
                produit -> {
                    System.out.print("\n Nom : "+ produit.nom());
                    System.out.print("\nLe Prix "+ produit.prix());
                    System.out.print("\nLa Catégorie: "+ produit.categorie());
                };
        getDetailProduit.accept(telephone);

        Supplier<Produit> createNewProduit = () -> new Produit("Nouveau Produit", 0.0,"");
        var p = createNewProduit.get();
        getDetailProduit.accept(p);

        Predicate<Produit> checkProductCategory = produit -> produit.categorie().equals("Électronique");
        var isTrue = checkProductCategory.test(telephone);

        UnaryOperator<Produit> increasePrice = produit -> {
            var increaseProduitPrice = (produit.prix() * INCREASE ) + produit.prix();
            return new Produit(produit.nom(), increaseProduitPrice, produit.categorie());
        };
        System.out.print("\n------------------------");
        var prod = increasePrice.apply(telephone);
        getDetailProduit.accept(prod);

        List<String> list = List.of("Java", "Scala", "Kotlin");
        List<String> newList = list.append("Clojure");
        var myList = newList.append("kkkk");
        System.out.println(myList);
    }

}
