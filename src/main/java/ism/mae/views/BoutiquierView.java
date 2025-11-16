package ism.mae.views;

import java.util.List;
import java.util.Scanner;

import ism.mae.entity.Commande;
import ism.mae.entity.LigneCommande;
import ism.mae.entity.Produit;
import ism.mae.service.CommandeService;
import ism.mae.service.ProduitService;

public class BoutiquierView {
    CommandeService CommandeService;
    
    ProduitService produitService;
    Scanner scanner = new Scanner(System.in);

    public int menu() {
        System.out.println("1. ajouter une commande");
        System.out.println("2. afficher les commandes");
        System.out.println("3. afficher une commande par son id");
        System.out.println("4. quitter");
        System.out.println("Entrer votre choix");
        return scanner.nextInt();
    }

    public Commande saisieCommande() {
        // 1. Crée un "panier" (List<LigneCommande> panier = new ArrayList<>()).
        // 2. Boucle "Ajouter un produit au panier ?" (oui/non) :
        // ■ Affiche les produits (via produitService.getAllProduits()).
        // ■ Demande à l'utilisateur de choisir un ID produit et une quantité.
        // ■ Récupère le Produit (via produitService.getProduitById()).
        // ■ Crée un LigneCommande (en utilisant le produit.getPu() pour prixUnitaire)
        // et l'ajoute au panier.
        // 3. Assigne le panier et le montant à l'objet Commande.
        Commande commande = Commande.builder().build();
        double montantTotal = 0;
        String reponse;
        do {
            System.out.println("Liste des produits disponibles :");
            List<Produit> produits = produitService.getAllProduits();
            for (Produit produit : produits) {
                System.out.println(produit);
            }
            System.out.println("Entrer l'id du produit à ajouter au panier :");
            int produitId = scanner.nextInt();
            System.out.println("Entrer la quantité :");
            double quantite = scanner.nextDouble();
            Produit produit = produitService.getProduitById(produitId).orElse(null);
            if (produit != null) {
                LigneCommande ligneCommande = LigneCommande.builder()
                        .produit(produit)
                        .quantite(quantite)
                        .prixUnitaire(produit.getPu())
                        .build();
                commande.getLignes().add(ligneCommande);
                montantTotal += produit.getPu() * quantite;
                
            } else {
                System.out.println("Produit non trouvé.");
            }
            System.out.println("Ajouter un autre produit au panier ? (oui/non)");
            reponse = scanner.next();
        } while (reponse.equalsIgnoreCase("oui"));
        commande.setMontantTotal(montantTotal);
        return commande;

    }

    public void afficherCommandes(List<Commande> commandes) {
        System.out.println("Liste des commandes");
        for (Commande commande : commandes) {
            System.out.println(commande);
        }
    }

    public void afficheCommadeById() {
        List<Commande> commandes = CommandeService.getAllCommandes();
        System.out.println("Entrer l'id de la commande ");
        int id = scanner.nextInt();
        for (Commande commande : commandes) {
            if (commande.getId() == id) {
                System.out.println(commande);
                return;
            }
        }

    }

    public void main() {
        int choix;

        do {
            choix = menu();
            scanner.nextLine();
            switch (choix) {
                case 1:
                    Commande commande = saisieCommande();
                    CommandeService.addCommande(commande);
                    break;
                case 2:
                    List<Commande> commandes = CommandeService.getAllCommandes();
                    afficherCommandes(commandes);
                    break;
                case 3:
                    afficheCommadeById();

                    break;

                default:
                    break;
            }
        } while (choix != 4);
    }
}