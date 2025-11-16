package ism.mae.service.impl;

import java.util.List;
import java.util.Optional;

import ism.mae.entity.Produit;
import ism.mae.repository.ProduitRepository;
import ism.mae.service.ProduitService;

public class ProduitServiceImpl implements ProduitService {
    // Couplage Faible ==> OCP
    private ProduitRepository produitRepository;

    // Dependency Injection
    public ProduitServiceImpl(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }
    @Override
    public boolean addProduit(Produit produit) {
        return produitRepository.insertProduit(produit);
    }
    public Optional<Produit> getProduitByCategorieName(String name) {
        return produitRepository.findProduitByCategorieName(name);
    }
    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAllProduits();
    }
    @Override
    public Optional<Produit> getProduitById(int id_produit) {
        return produitRepository.findProduitById(id_produit);
    }
}
