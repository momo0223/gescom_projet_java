package ism.mae.views;

import java.util.List;
import java.util.Scanner;

import ism.mae.entity.Categorie;
import ism.mae.entity.Produit;
import ism.mae.service.CategorieService;
import ism.mae.service.ProduitService;

public class RsView {

    private CategorieService categorieService;
    private Scanner scanner = new Scanner(System.in);
    private ProduitService ProduitService;

    public RsView(CategorieService categorieService, ProduitService produitService) {
        this.categorieService = categorieService;
        this.ProduitService = produitService;
    }

    private RsView() {
    }

    public Categorie saisieCategorie() {
        String libelle;
        do {
            System.out.println("Entrer le Name de la categorie");
            libelle = scanner.nextLine();
        } while (libelle.equals(""));
        return Categorie.builder()
                .name(libelle)
                .build();

    }

    public Produit saisieProduit() {
        String name;
        double qteStock;
        double pu;
        String catName;
        do {
            System.out.println("Entrer le Name du produit");
            name = scanner.nextLine();
        } while (name.equals(""));

        System.out.println("Entrer la quantite en stock");
        qteStock = scanner.nextDouble();

        System.out.println("Entrer le prix unitaire");
        pu = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("Entrer la Categorie du produit");
        catName = scanner.nextLine();

        Categorie categorie = categorieService.getCategorieByName(catName).orElse(null);

        return Produit.builder()
                .name(name)
                .qteStock(qteStock)
                .pu(pu)
                .categorie(categorie)
                .build();

    }

    public void afficheCategories(List<Categorie> categories) {
        for (Categorie categorie : categories) {
            System.out.println(categorie);
        }
    }

    public void afficheProduit(List<Produit> produits) {
        for (Produit produit : produits) {
            System.out.println(produit);
        }
    }

    public void afficheProduitByCategorie(String cat_name, List<Produit> produits) {
        for (Produit produit : produits) {
            if (produit.getCategorie().getName().equalsIgnoreCase(cat_name)) {
                System.out.println(produit);
            }
        }
    }

    public int menu() {
        System.out.println("1-Ajouter Categorie");
        System.out.println("2-Lister toutes les Categories");
        System.out.println("3-Ajouter Produit");
        System.out.println("4-Lister tous les Produits");
        System.out.println("5-filtrer les produits par Categorie");
        System.out.println("6-Deconnexion");
        System.out.println("Faites votre choix");
        return scanner.nextInt();
    }

    public void main() {
        int choix;

        do {
            choix = menu();
            scanner.nextLine();
            switch (choix) {
                case 1:

                    Categorie categorie = saisieCategorie();
                    if (categorieService.getCategorieByName(categorie.getName()).isPresent()) {
                        System.out.println("Cette Categorie existe Deja");
                    } else {
                        categorieService.addCategorie(categorie);
                    }

                    break;
                case 2:
                    List<Categorie> categories = categorieService.getAllCategories();
                    afficheCategories(categories);
                    break;
                case 3:
                    Produit produit = saisieProduit();

                    if (ProduitService.getProduitByCategorieName(produit.getCategorie().getName()).isPresent()) {
                        System.out.println("Cette Categorie existe Deja");
                    } else {
                        ProduitService.addProduit(produit);
                    }

                    break;
                case 4:
                    List<Produit> produits = ProduitService.getAllProduits();
                    afficheProduit(produits);
                    break;
                case 5:
                    List<Produit> produits2 = ProduitService.getAllProduits();
                    System.out.println("Entrer la Categorie du produit");
                    String cat_name = scanner.nextLine();
                    afficheProduitByCategorie(cat_name, produits2);
                    break;
                default:
                    break;
            }

        } while (choix != 6);
    }

}
