package ism.mae.repository.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ism.mae.entity.Produit;
import ism.mae.repository.ProduitRepository;

public class ProduitRepositoryImpl implements ProduitRepository {
    @Override
    public boolean insertProduit(Produit produit) {
        // INSERT INTO `categories` (`id`, `name`) VALUES (NULL, 'Pharmaceutiques');
        // JBDC ==>Api (Application Programming Interface) ensemble de d'interfaces et
        // de classe abstraites
        // Driver(Code specifique d'un SGBD)==> Driver est une implementation de JDBC
        int result = 0;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try {
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gescom", "root", "");
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO `produits` (`id`, `name`, `pu`, `qteStock`, `categorie_id`) VALUES (NULL, ?, ?, ?, ?)");
                ps.setString(1, produit.getName());
                ps.setDouble(2, produit.getPu());
                ps.setDouble(3, produit.getQteStock());
                ps.setInt(4, produit.getCategorie().getId());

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
    public Optional<Produit> findProduitByCategorieName(String name) {
        // SELECT * FROM `categories` WHERE `name` like 'Alimentaire';
        // JBDC ==>Api (Application Programming Interface) ensemble de d'interfaces et
        // de classe abstraites
        // Driver(Code specifique d'un SGBD)==> Driver est une implementation de JDBC

        try {
            // 2-Charger le Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 3-Ouvre la connexion a la BD

            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gescom", "root", "");

            // 4-Execute la requete Select

            PreparedStatement ps = conn.prepareStatement("SELECT * FROM `produits` WHERE `name` like ?");
            ps.setString(1, name);
            // 5-Execution et Recuperation du Resultat
            /*
             * ResultSet rs= ps.executeQuery();
             * rs.next(): Verifie est qu'il reste une ligne dans resultset
             * true alors il recupere la ligne et le stocke dans rs
             * sinon il retourne false
             */

            ResultSet rs = ps.executeQuery();// Jeu de Resultat avec des types de BD
            Produit produit = null;
            if (rs.next()) {
                // rs ==> contient les donnees de la ligne encours(Type de BD)
                // Convertir les Types de Bd en type Java
                // rs.getType("coloumName") ==> rs.getInt("id"), rs.getString("name")

                produit = produit.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .qteStock(rs.getInt("qteStock"))
                        .pu(rs.getDouble("pu"))
                        .categorie(null) // A completer plus tard
                        .build();
            }

            return produit == null ? Optional.empty() : Optional.of(produit);

        } catch (Exception e) {
            System.out.println("Erreur de chargement du Driver");
        }
        return Optional.empty();

    }

    @Override
    public List<Produit> findAllProduits() {
        List<Produit> produits = new ArrayList<>();
        try {
            // 2-Charger le Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            try {
                // 3-Ouvre la connexion a la BD
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gescom", "root", "");
                // 4-Execution de la requete
                PreparedStatement ps = conn.prepareStatement("SELECT * FROM `produits`");
                // 5-Execute et Recupere le Resultat
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    produits.add(
                            Produit
                                    .builder()
                                    .id(rs.getInt("id"))
                                    .name(rs.getString("name"))
                                    .qteStock(rs.getDouble("qteStock"))
                                    .pu(rs.getDouble("pu"))
                                    .categorie(null) // A completer plus tard
                                    .build());
                }
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return produits;

    }

    @Override
    public Optional<Produit> findProduitById(int id_produit) {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gescom", "root", "");
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM `produits` WHERE `id` like ?");
            ps.setInt(1, id_produit);
            ResultSet rs = ps.executeQuery();// Jeu de Resultat avec des types de BD
            Produit produit = null;
            if (rs.next()) {

                produit = produit.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .qteStock(rs.getInt("qteStock"))
                        .pu(rs.getDouble("pu"))
                        .categorie(null) // A completer plus tard
                        .build();
            }
            return produit == null ? Optional.empty() : Optional.of(produit);

        } catch (Exception e) {
            System.out.println("Erreur de chargement du Driver");
        }
        return Optional.empty();

    }
}
