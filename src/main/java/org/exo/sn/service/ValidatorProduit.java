package org.exo.sn.service;

import io.vavr.collection.List;
import io.vavr.collection.Seq;
import io.vavr.control.Option;
import io.vavr.control.Validation;
import org.exo.sn.model.Produit;


import static io.vavr.API.*;

public class ValidatorProduit {

    public static Validation<Seq<String>, Produit> produitValidation(Produit produit){
        return Validation.combine(
                validNomProduit(produit.nom()),
                validerPrix(produit.prix()),
                validerCategorie(produit.categorie())
        ).ap(Produit::new);
    }
    public static Validation<Seq<String>, Produit> validateProductTwo(Produit produit) {
        return Option.of(produit)
                .toValidation(() -> Seq.of("Le produit est null"))  // Changement ici : Seq au lieu de List
                .flatMap(p -> Validation.combine(
                        validNomProduit(p.nom()),
                        validerPrix(p.prix()),
                        validerCategorie(p.categorie())
                ).ap(Produit::new));
    }
    private static Validation<String, String> validNomProduit(String nomProduit){
        return (nomProduit != null && !nomProduit.isBlank())
                ? Validation.valid(nomProduit)
                : Validation.invalid("Le nom ne doit pas être vide.");
    }
    private static Validation<String, Double> validerPrix(double prix) {
        return (prix > 10)
                ? Validation.valid(prix)
                : Validation.invalid("Le prix doit être supérieur à 10€.");
    }

    private static Validation<String, String> validerCategorie(String categorie) {
        return (categorie != null && !categorie.isBlank())
                ? Validation.valid(categorie)
                : Validation.invalid("La catégorie ne doit pas être vide.");
    }
    public static Validation<Error, Produit> validateProduct(final Produit product) {
        return Option(product).isDefined() ? Valid(product) : Invalid(new Error());
    }

    public static Validation<Error, Produit> validation(final Produit produit) {
        return Option(produit).toValidation(Error::new);
    }
}
