package org.example.Gestores;

import org.example.Juego;

import java.sql.*;

public class GestorBBDD {

    private Connection con;

    public GestorBBDD(Connection con) {
        this.con = con;
    }

    public void insertarJuego(Juego j) {
        try {
            con.setAutoCommit(false);
            if (j.getTitle().equalsIgnoreCase("God of War")) {
                System.out.println("\n[❌] NO SE PUEDE INSERTAR EL JUEGO..");
                con.rollback();
                return;
            }

            PreparedStatement ps = con.prepareStatement("INSERT INTO Juego_GameCube VALUES (?, ?, ?, ?, ?, ?, ?)");
            ps.setInt(1, j.getIdGame());
            ps.setString(2, j.getTitle());
            ps.setString(3, j.getDeveloper());
            ps.setString(4, j.getPublisher());
            ps.setString(5, j.getEuropePAL());
            ps.setString(6, j.getJapan());
            ps.setString(7, j.getNorthAmerica());
            ps.executeUpdate();

            con.commit();
            System.out.println("\n[✅] JUEGO INSERTADO CORRECTAMENTE! ");
        } catch (SQLException e) {
            System.out.println("\n[❌] ERROR..." + e.getMessage());
        }
    }

    public void modificarJuego(Juego j) {
        try {
            con.setAutoCommit(false);
            if (j.getPublisher().equalsIgnoreCase("Sony")) {
                System.out.println("\n[❌] COMPAÑÍA NO PERMITIDA...");
                con.rollback();
                return;
            }

            PreparedStatement ps = con.prepareStatement("UPDATE Juego_GameCube SET Title=?, Developer=?, Publisher=?, Europe__PAL=?, Japan=?, North_America=? WHERE ID_Game=?");
            ps.setString(1, j.getTitle());
            ps.setString(2, j.getDeveloper());
            ps.setString(3, j.getPublisher());
            ps.setString(4, j.getEuropePAL());
            ps.setString(5, j.getJapan());
            ps.setString(6, j.getNorthAmerica());
            ps.setInt(7, j.getIdGame());
            ps.executeUpdate();

            con.commit();
            System.out.println("\n[✅] JUEGO MODIFICADO CORRECTAMENTE!");
        } catch (SQLException e) {
            System.out.println("\n[❌] ERROR... " + e.getMessage());
        }
    }

    public void juegosPorCompania() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT Publisher, COUNT(*) as total FROM Juego_GameCube GROUP BY Publisher");
            while (rs.next()) {
                System.out.println(rs.getString("Publisher") + ": " + rs.getInt("total") + " juegos");
            }
        } catch (SQLException e) {
            System.out.println("\n[❌] ERROR..." + e.getMessage());
        }
    }
}
