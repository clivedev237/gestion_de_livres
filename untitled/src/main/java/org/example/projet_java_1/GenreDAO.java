package org.example.projet_java_1;

// SUPPRIMEZ CET IMPORT
// import org.example.DatabaseConnection;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class GenreDAO {
    private static Map<String, Integer> cacheGenres = new HashMap<>();

    static {
        chargerGenres();
    }

    public static void chargerGenres() {
        try (Connection conn = DatabaseConnection.getConnection(); // OK, même package
             Statement stmt = conn.createStatement()) {

            // Créer la table si elle n'existe pas
            String createTable = "CREATE TABLE IF NOT EXISTS Genre (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "nom VARCHAR(50) UNIQUE NOT NULL" +
                    ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4";
            stmt.execute(createTable);

            // Charger les données
            String sql = "SELECT id, nom FROM Genre";
            ResultSet rs = stmt.executeQuery(sql);

            cacheGenres.clear();
            while (rs.next()) {
                cacheGenres.put(rs.getString("nom"), rs.getInt("id"));
            }

            // Si table vide, insérer les genres par défaut
            if (cacheGenres.isEmpty()) {
                insererGenresParDefaut(conn);
            }

            System.out.println("Genres chargés depuis MySQL : " + cacheGenres.size());

        } catch (SQLException e) {
            System.err.println("Erreur lors du chargement des genres : " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void insererGenresParDefaut(Connection conn) throws SQLException {
        String sql = "INSERT IGNORE INTO Genre (nom) VALUES (?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (Genre genre : Genre.values()) {
                pstmt.setString(1, genre.name());
                pstmt.executeUpdate();
            }
        }

        // Recharger le cache
        chargerGenres();
    }

    public static int getIdGenre(String nomGenre) {
        nomGenre = nomGenre.toUpperCase();

        // Chercher dans le cache
        if (cacheGenres.containsKey(nomGenre)) {
            return cacheGenres.get(nomGenre);
        }

        // Si pas trouvé, créer le genre
        try (Connection conn = DatabaseConnection.getConnection(); // OK
             PreparedStatement pstmt = conn.prepareStatement(
                     "INSERT IGNORE INTO Genre (nom) VALUES (?)",
                     Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, nomGenre);
            pstmt.executeUpdate();

            // Récupérer l'ID généré
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int newId = rs.getInt(1);
                if (newId > 0) {
                    cacheGenres.put(nomGenre, newId);
                    return newId;
                } else {
                    // Si INSERT IGNORE n'a pas inséré (déjà existant), chercher l'ID
                    return getIdGenreExistant(conn, nomGenre);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erreur création genre : " + e.getMessage());
        }

        return 1; // ID par défaut
    }

    private static int getIdGenreExistant(Connection conn, String nomGenre) throws SQLException {
        String sql = "SELECT id FROM Genre WHERE nom = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, nomGenre);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                cacheGenres.put(nomGenre, id);
                return id;
            }
        }
        return 1;
    }

    public static int getIdGenre(Genre genre) {
        if (genre == null) return 1;
        return getIdGenre(genre.name());
    }

    public static Genre getGenreById(int id) {
        for (Map.Entry<String, Integer> entry : cacheGenres.entrySet()) {
            if (entry.getValue() == id) {
                try {
                    return Genre.valueOf(entry.getKey());
                } catch (IllegalArgumentException e) {
                    return Genre.ROMAN;
                }
            }
        }

        // Si pas dans le cache, chercher en base
        try (Connection conn = DatabaseConnection.getConnection(); // OK
             PreparedStatement pstmt = conn.prepareStatement("SELECT nom FROM Genre WHERE id = ?")) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String nom = rs.getString("nom");
                cacheGenres.put(nom, id);
                return Genre.valueOf(nom);
            }
        } catch (SQLException | IllegalArgumentException e) {
            System.err.println("Erreur récupération genre : " + e.getMessage());
        }

        return Genre.ROMAN;
    }

    public static Map<String, Integer> getAllGenres() {
        return new HashMap<>(cacheGenres);
    }

    public static void afficherGenres() {
        System.out.println("\n=== LISTE DES GENRES ===");
        for (Map.Entry<String, Integer> entry : cacheGenres.entrySet()) {
            System.out.println(entry.getValue() + " - " + entry.getKey());
        }
        System.out.println("=======================");
    }
}