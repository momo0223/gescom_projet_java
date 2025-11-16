package ism.mae.service;

import java.util.List;
import java.util.Optional;

import ism.mae.entity.Produit;

public interface ProduitService {
    public boolean addProduit(Produit produit);
    Optional<Produit> getProduitByCategorieName(String cat_name);
    List<Produit> getAllProduits();
    Optional<Produit> getProduitById(int  id_produit);
}
    

