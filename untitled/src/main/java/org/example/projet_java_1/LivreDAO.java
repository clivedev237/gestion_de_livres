package org.example.projet_java_1;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreDAO {

    // Créer la table livre si elle n'existe pas
    public static void creerTableLivre() {
        String sql = "CREATE TABLE IF NOT EXISTS Livre (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "nom VARCHAR(255) NOT NULL, " +
                "nom_auteur VARCHAR(255) NOT NULL, " +
                "annee_publication INT, " +
                "genre_id INT, " +
                "FOREIGN KEY (genre_id) REFERENCES Genre(id) ON DELETE SET NULL, " +
                "INDEX idx_nom (nom), " +
                "INDEX idx_auteur (nom_auteur), " +
                "INDEX idx_annee (annee_publication)" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("✅ Table 'Livre' vérifiée/créée.");
        } catch (SQLException e) {
            System.err.println("❌ Erreur création table Livre : " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ... (le reste du code LivreDAO reste inchangé)
    // Assurez-vous de retirer l'import incorrect
}