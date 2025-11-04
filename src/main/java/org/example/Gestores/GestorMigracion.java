package org.example.Gestores;

import java.sql.*;

public class GestorMigracion {

    public void crearTablas(Connection conInicio, Connection conFinal) {
        try {
            DatabaseMetaData meta = conInicio.getMetaData();
            ResultSet tablas = meta.getTables(null, null, "%", new String[]{"TABLE"});

            while (tablas.next()) {
                String nombreTabla = tablas.getString("TABLE_NAME");

                if (nombreTabla.equalsIgnoreCase("sqlite_sequence")) {
                    continue;
                }

                System.out.println("\n[✅] CREANDO TABLA: " + nombreTabla);

                Statement st = conInicio.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM " + nombreTabla + " LIMIT 1");
                ResultSetMetaData rsMeta = rs.getMetaData();

                StringBuilder sql = new StringBuilder("CREATE TABLE IF NOT EXISTS " + nombreTabla + " (");
                for (int i = 1; i <= rsMeta.getColumnCount(); i++) {
                    sql.append(rsMeta.getColumnName(i)).append(" TEXT");
                    if (i < rsMeta.getColumnCount()) sql.append(", ");
                }
                sql.append(");");

                Statement stFinal = conFinal.createStatement();
                stFinal.execute(sql.toString());
                System.out.println("\n[✅] TABLA CREADA CORRECTAMENTE CON NOMBRE -> " + nombreTabla);
            }
        } catch (SQLException e) {
            System.out.println("\n[❌] ERROR A LA HORA DE CREAR TABLAS..." + e.getMessage());
        }
    }

    public void pasarDatos(Connection conInicio, Connection conFinal) {
        try {
            Statement st = conInicio.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Juego_GameCube");

            PreparedStatement ps = conFinal.prepareStatement(
                    "INSERT INTO Juego_GameCube VALUES (?, ?, ?, ?, ?, ?, ?)");

            while (rs.next()) {
                ps.setInt(1, rs.getInt("ID_Game"));
                ps.setString(2, rs.getString("Title"));
                ps.setString(3, rs.getString("Developer"));
                ps.setString(4, rs.getString("Publisher"));
                ps.setString(5, rs.getString("Europe__PAL"));
                ps.setString(6, rs.getString("Japan"));
                ps.setString(7, rs.getString("North_America"));
                ps.executeUpdate();
            }
            System.out.println("\n[✅] DATOS COPIADOS DE FORMA CORRECTA!");
        } catch (SQLException e) {
            System.out.println("\n[❌] ERROR..." + e.getMessage());
        }
    }

}
