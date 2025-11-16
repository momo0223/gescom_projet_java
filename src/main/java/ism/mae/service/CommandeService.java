package ism.mae.service;

import java.util.List;
import java.util.Optional;

import ism.mae.entity.Commande;

public interface CommandeService {
    boolean addCommande(Commande commande);
    List<Commande> getAllCommandes();
    Optional<Commande> getCommandeById(int commandeId);
}
