package ism.mae.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
@Builder
@ToString

public class LigneCommande {
    private int id;
    private double quantite;
    private double prixUnitaire;
    private Commande commande;
    private Produit produit;
}
