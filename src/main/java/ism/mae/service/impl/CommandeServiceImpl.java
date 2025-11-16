package ism.mae.service.impl;

import java.util.List;
import java.util.Optional;

import ism.mae.entity.Commande;
import ism.mae.repository.CommandeRepository;
import ism.mae.repository.ProduitRepository;
import ism.mae.service.CommandeService;

public class CommandeServiceImpl implements CommandeService {
    //Couplage Faible ==> OCP
      private CommandeRepository commandeRepository;
    //Dependency Injection
      public CommandeServiceImpl(CommandeRepository commandeRepository , ProduitRepository produitRepository) {
        this.commandeRepository = commandeRepository;
        
      }
      @Override
      public boolean addCommande(Commande commande) {
        return commandeRepository.insertCommande(commande);
      }
      public Optional<Commande> getCommandeById(int id) {
          return commandeRepository.findById(id);
      }
      @Override
      public List<Commande> getAllCommandes() {
         return commandeRepository.findAllCommandes();
      }
}
