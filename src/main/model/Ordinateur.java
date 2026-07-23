package main.model;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;

public class Ordinateur {
    int id;
    Modele modele;
    int ram;
    int stockage;
    String processeur;

    public Ordinateur(Modele modele, String processeur, int ram, int stockage) {
        this.modele = modele;
        this.ram = ram;
        this.stockage = stockage;
        this.processeur = processeur;
    }
    public Ordinateur() {
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public Modele getModele() {
        return modele;
    }
    public void setModele(Modele modele) {
        this.modele = modele;
    }

    public int getRam() {
        return ram;
    }
    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getStockage() {
        return stockage;
    }
    public void setStockage(int stockage) {
        this.stockage = stockage;
    }

    public String getProcesseur() {
        return processeur;
    }
    public void setProcesseur(String processeur) {
        this.processeur = processeur;
    }

    public static void save(Ordinateur ordi) {
        try {
            Database db = new Database();
            Connection conn = db.dbconnect();
            String sql = "INSERT INTO ordinateur (id_modele, ram, stockage, processeur) VALUES (?, ?, ?, ?)";
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, ordi.getModele().getId());
            stmt.setInt(2, ordi.getRam());
            stmt.setInt(3, ordi.getStockage());
            stmt.setString(4, ordi.getProcesseur());
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
    }

    public static Vector findAll() {
        Vector ordinateurs = new Vector();

        try {
            Database db = new Database();
            Connection conn = db.dbconnect();

            String sql = "SELECT * FROM ordinateur ORDER BY id_ordinateur ASC";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("id_ordinateur");
                int idModele = rs.getInt("id_modele");
                String processeur = rs.getString("processeur");
                int ram = rs.getInt("ram");
                int stockage = rs.getInt("stockage");

                Modele modele = Modele.getById(idModele);

                Ordinateur ordinateur =
                    new Ordinateur(modele, processeur, ram, stockage);

                ordinateur.setId(id);
                ordinateurs.add(ordinateur);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ordinateurs;
    }

    public static Ordinateur getById(int id) {
        Ordinateur ordinateur = null;

        try {
            Database db = new Database();
            Connection conn = db.dbconnect();

            String sql = "SELECT * FROM ordinateur WHERE id_ordinateur = ?";
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int idModele = rs.getInt("id_modele");
                String processeur = rs.getString("processeur");
                int ram = rs.getInt("ram");
                int stockage = rs.getInt("stockage");

                Modele modele = Modele.getById(idModele);

                ordinateur =
                    new Ordinateur(modele, processeur, ram, stockage);

                ordinateur.setId(id);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ordinateur;
    }

    public static void update(Ordinateur ordi) {
        try {
            Database db = new Database();
            Connection conn = db.dbconnect();
            String sql = "UPDATE ordinateur SET id_modele = ?, ram = ?, stockage = ?, processeur = ? WHERE id_ordinateur = ?";
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, ordi.getModele().getId());
            stmt.setInt(2, ordi.getRam());
            stmt.setInt(3, ordi.getStockage());
            stmt.setString(4, ordi.getProcesseur());
            stmt.setInt(5, ordi.getId());
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
    }

    public static void delete(int id) throws Exception {
        Connection conn = null;
        java.sql.PreparedStatement stmt = null;
        try {
            Database db = new Database();
            conn = db.dbconnect();
            String sql = "DELETE FROM ordinateur WHERE id_ordinateur = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if(stmt != null) {
                stmt.close();
            }
            if(conn != null) {
                conn.close();
            }
        }
    }

    public static void insertOrdiEtat(int id_ordinateur, int id_etat, String observations, Date date) {
        try {
            Database db = new Database();
            Connection conn = db.dbconnect();
            String sql = "INSERT INTO ordinateur_etat (id_ordinateur, id_etat, observations, date_changement) VALUES (?, ?, ?, ?)";
            java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id_ordinateur);
            stmt.setInt(2, id_etat);
            stmt.setString(3, observations);
            stmt.setDate(4, date);
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
    }
}
