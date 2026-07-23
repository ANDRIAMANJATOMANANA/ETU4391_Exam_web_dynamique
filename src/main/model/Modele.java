package main.model;
import java.sql.Connection;
import java.util.Vector;

public class Modele {
    int id_modele;
    String libelle;
    Marque marque;

    public Modele(int id_modele, String libelle, Marque marque) {
        this.id_modele = id_modele;
        this.libelle = libelle;
        this.marque = marque;
    }
    public Modele() {
    }

    public int getId() {
        return id_modele;
    }
    public void setId(int id_modele) {
        this.id_modele = id_modele;
    }
    
    public String getLibelle() {
        return libelle;
    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Marque getMarque() {
        return marque;
    }
    public void setMarque(Marque marque) {
        this.marque = marque;
    }

    public static Vector findAll() {
        Vector modeles = new Vector();
        try {
            Database db = new Database();
            Connection conn = db.dbconnect();
            String sql = "SELECT * FROM modele";
            java.sql.Statement stmt = conn.createStatement();
            java.sql.ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                int id_modele = rs.getInt("id_modele");
                String libelle = rs.getString("libelle");
                int id_marque = rs.getInt("id_marque");
                Marque marque = new Marque();
                Marque marqueObj = marque.getById(id_marque);
                Modele modele = new Modele(id_modele, libelle, marqueObj);
                modeles.add(modele);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return modeles;
    }

    public static Modele getById(int id_modele) {
        Modele modele = null;
        try {
            Database db = new Database();
            Connection conn = db.dbconnect();
            String sql = "SELECT * FROM modele WHERE id_modele = ?";
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id_modele);
            java.sql.ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String libelle = rs.getString("libelle");
                int id_marque = rs.getInt("id_marque");
                Marque marque = new Marque();
                Marque marqueObj = marque.getById(id_marque);
                modele = new Modele(id_modele, libelle, marqueObj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return modele;
    }

}
