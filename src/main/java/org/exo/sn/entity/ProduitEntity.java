package org.exo.sn.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProduitEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String nom;
    private  double prix;
    private  String categorie;


    public ProduitEntity(Long id, String nom, double prix, String categorie) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.categorie = categorie;
    }

    private ProduitEntity(Builder builder) {
        id = builder.id;
        setNom(builder.nom);
        setPrix(builder.prix);
        setCategorie(builder.categorie);
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public static final class Builder {
        private Long id;
        private String nom;
        private double prix;
        private String categorie;

        private Builder() {
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder id(Long val) {
            id = val;
            return this;
        }

        public Builder nom(String val) {
            nom = val;
            return this;
        }

        public Builder prix(double val) {
            prix = val;
            return this;
        }

        public Builder categorie(String val) {
            categorie = val;
            return this;
        }

        public ProduitEntity build() {
            return new ProduitEntity(this);
        }
    }
}
