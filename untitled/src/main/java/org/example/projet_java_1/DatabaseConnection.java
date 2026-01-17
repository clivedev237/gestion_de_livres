package org.example.projet_java_1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


import static java.sql.DriverManager.getConnection;

public class DatabaseConnection {
    private static Connection connection = null;

    // Configuration MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/bibliotheque1";
    private static final String USER = "root";
    private static final String PASSWORD = "MonPass@2025";

    // Changez selon votre configuration

    // Paramètres de connexion supplémentaires
   // private static final String PARAMS = "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    private DatabaseConnection(){}

    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Nouveau driver MySQL 8+
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL , USER, PASSWORD);

                System.out.println("✅ Connexion à MySQL établie !");

            } catch (SQLException e) {
                System.err.println("❌ Erreur de connexion à MySQL : " + e.getMessage());
                e.printStackTrace();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        return connection;
    }}

//    public static void closeConnection() {
//        if (connection != null) {
//            try {
//                connection.close();
//                connection = null;
//                System.out.println("Connexion MySQL fermée !");
//            } catch (SQLException e) {
//                System.err.println("Erreur lors de la fermeture : " + e.getMessage());
//            }
//        }
//    }

    // Test de connexion
//    public static void testConnection() {
//        try {
//            Connection conn = getConnection();
//            if (conn != null && !conn.isClosed()) {
//                System.out.println("✅ Connexion à MySQL réussie !");
//                System.out.println("   Serveur : " + conn.getMetaData().getURL());
//                System.out.println("   Version : " + conn.getMetaData().getDatabaseProductVersion());
//            }
//        } catch (SQLException e) {
//            System.err.println("❌ Échec de connexion : " + e.getMessage());
//        }
//    }

    // Créer la base de données si elle n'existe pas
//    public static void creerBaseDeDonnees() {
//        String urlSansDB = "jdbc:mysql://localhost:3306";
//
//        try (Connection conn = DriverManager.getConnection(urlSansDB, USER, PASSWORD);
//             java.sql.Statement stmt = conn.createStatement()) {
//
//            // Créer la base de données si elle n'existe pas
//            String sql = "CREATE DATABASE IF NOT EXISTS bibliotheque_db " +
//                    "CHARACTER SET utf8mb4 " +
//                    "COLLATE utf8mb4_unicode_ci";
//            stmt.executeUpdate(sql);
//            System.out.println("✅ Base de données 'bibliotheque_db' vérifiée/créée.");
//
//        } catch (SQLException e) {
//            System.err.println("❌ Erreur création base de données : " + e.getMessage());
//        }
//    }
