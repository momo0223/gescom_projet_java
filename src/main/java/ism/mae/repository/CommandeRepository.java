package ism.mae.repository;

import java.util.List;
import java.util.Optional;

import ism.mae.entity.Commande;

public interface CommandeRepository {
    boolean insertCommande(Commande commande);
    List<Commande> findAllCommandes();
    Optional<Commande> findById(int commandeId);
}
