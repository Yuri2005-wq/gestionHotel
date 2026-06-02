package com.gestionhotel.gestionhotel;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager; //Le gestionnaire qui charge le pilote JDBC SQLite et établit la connexion physique vers le fichier.
import java.sql.SQLException;
import java.sql.Statement; //L'objet utilisé pour envoyer et exécuter des requêtes SQL brutes vers la base de données
import java.util.stream.Collector;
import java.util.stream.Collectors;


public class Database {
    private static final String URL = "jdbc:sqlite:hotel.db";
    //metode qui retourn une connection sqlite
    public static Connection getConnexion() throws SQLException{
        return DriverManager.getConnection(URL);
    }
    public static void initializeDatabase(){
        try(Connection conn = getConnexion(); Statement stmt = conn.createStatement()){
            InputStream is = Database.class.getResourceAsStream("DB.sql");

            if (is == null){
                System.err.println("Fichier DB.sql introuvables dans les ressources");
                return;
            }
            String sqlScript = new BufferedReader(new InputStreamReader(is)).lines().collect(Collectors.joining("\n"));
            stmt.executeUpdate(sqlScript);
            System.out.println("base de donnée initialisée avec succées");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
