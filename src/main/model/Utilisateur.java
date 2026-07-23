package main.model;

import java.sql.*;

public class Utilisateur {
    int id_utilisateur;
    String nom_utilisateur;
    String email;
    String mot_de_passe;
    String role;

    public Utilisateur(int id_utilisateur, String nom_utilisateur, String email, String mot_de_passe, String role) {
        this.id_utilisateur = id_utilisateur;
        this.nom_utilisateur = nom_utilisateur;
        this.email = email;
        this.mot_de_passe = mot_de_passe;
        this.role = role;
    }
    public Utilisateur() {
    }

    public int getId_utilisateur() {
        return id_utilisateur;
    }
    public void setId_utilisateur(int id_utilisateur) {
        this.id_utilisateur = id_utilisateur;
    }

    public String getNom_utilisateur() {
        return nom_utilisateur;
    }
    public void setNom_utilisateur(String nom_utilisateur) {
        this.nom_utilisateur = nom_utilisateur; 
    }

    public String getMot_de_passe() {
        return mot_de_passe;
    }
    public void setMot_de_passe(String mot_de_passe) {
        this.mot_de_passe = mot_de_passe;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }

    public static boolean checkLogin(String email, String mot_de_passe) {
        try {
            Database db = new Database();
            Connection conn = db.dbconnect();
            String query = "SELECT * FROM utilisateur WHERE email = '" + email + "' AND mot_de_passe = '" + mot_de_passe + "'";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Utilisateur getByEmail(String email) {
        Utilisateur utilisateur = null;
        try {
            Database db = new Database();
            Connection conn = db.dbconnect();
            String query = "SELECT * FROM utilisateur WHERE email = '" + email + "'";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            if (rs.next()) {
                int id_utilisateur = rs.getInt("id_utilisateur");
                String nom_utilisateur = rs.getString("nom_utilisateur");
                String mot_de_passe = rs.getString("mot_de_passe");
                String role = rs.getString("role");
                utilisateur = new Utilisateur(id_utilisateur, nom_utilisateur, email, mot_de_passe, role);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return utilisateur;
    }
}
