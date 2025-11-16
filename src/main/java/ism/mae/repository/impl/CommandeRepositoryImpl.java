package ism.mae.repository.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ism.mae.entity.Commande;
import ism.mae.repository.CommandeRepository;

public class CommandeRepositoryImpl implements CommandeRepository {
    @Override
    public boolean insertCommande(Commande commande) {

        int result = 0;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try {
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gescom", "root", "");
                PreparedStatement ps = conn.prepareStatement("SELECT * FROM `commandes` WHERE `id` like ?");
                ps.setInt(1, commande.getId());

                result = ps.executeUpdate();// Requete de MAJ(insert, update,delete)
            } catch (SQLException e) {

                e.printStackTrace();
            }

        } catch (ClassNotFoundException e) {

            e.printStackTrace();
        }
        return result != 0;
    }

    @Override
    public Optional<Commande> findById(int commandeId) {

        try {
            // 2-Charger le Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 3-Ouvre la connexion a la BD
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gescom", "root", "");

            PreparedStatement ps = conn.prepareStatement("SELECT * FROM `commandes` WHERE `id` like ?");
            ps.setInt(1, commandeId);
            // 5-Execution et Recuperation du Resultat

            ResultSet rs = ps.executeQuery();// Jeu de Resultat avec des types de BD
            Commande commande = null;
            if (rs.next()) {

                commande = Commande.builder()
                        .id(rs.getInt("id"))
        
                        .build();
            }

            return commande == null ? Optional.empty() : Optional.of(commande);

        } catch (Exception e) {
            System.out.println("Erreur de chargement du Driver");
        }
        return Optional.empty();

    }

    @Override
    public List<Commande> findAllCommandes() {
        List<Commande> commandes = new ArrayList<>();
        try {
            // 2-Charger le Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            try {
                // 3-Ouvre la connexion a la BD
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gescom", "root", "");
                // 4-Execution de la requete
                PreparedStatement ps = conn.prepareStatement("SELECT * FROM `commandes`");
                // 5-Execute et Recupere le Resultat
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    commandes.add(
                            Commande
                                    .builder()
                                    .id(rs.getInt("id"))
                                    .montantTotal(rs.getDouble("montant_total"))
                                    .build());
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return commandes;

    }
}
