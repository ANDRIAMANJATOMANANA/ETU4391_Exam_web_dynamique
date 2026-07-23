package main.model;
import java.sql.Connection;

public class Marque {
    int id_marque;
    String libelle;

    public Marque(int id_marque, String libelle) {
        this.id_marque = id_marque;
        this.libelle = libelle;
    }
    public Marque() {
    }

    public int getId() {
        return id_marque;
    }
    public void setId(int id_marque) {
        this.id_marque = id_marque;
    }

    public String getLibelle() {
        return libelle;
    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Marque getById(int id_marque) {
        Marque marque = null;
        try {
            Database db = new Database();
            Connection conn = db.dbconnect();
            String sql = "SELECT * FROM marque WHERE id_marque = ?";
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id_marque);
            java.sql.ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String libelle = rs.getString("libelle");
                marque = new Marque(id_marque, libelle);
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return marque;
    }
}
