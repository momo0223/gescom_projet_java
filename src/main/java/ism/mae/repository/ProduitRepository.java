package ism.mae.repository;

import java.util.List;
import java.util.Optional;

import ism.mae.entity.Produit;

public interface ProduitRepository {
    boolean insertProduit(Produit produit);
    Optional<Produit> findProduitByCategorieName(String cat_name);
    List<Produit> findAllProduits();
    Optional<Produit> findProduitById(int  id_produit);
}
