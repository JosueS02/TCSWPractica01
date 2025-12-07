package org.uv.tcswpractica01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author josue
 */
public class ConexionBD {
    private static ConexionBD instance;
    private Connection connection;
    private Connection con = null;

    private static final String URL = "jdbc:postgresql://localhost:5433/hospital_db"; 
    private static final String USER = "postgres"; 
    private static final String PASSWORD = "123"; 

    private ConexionBD() {
        try {
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión a PostgreSQL establecida.");
            crearTablaPacientes();
        } catch (SQLException e) {
            System.err.println("Error de conexión a PostgreSQL: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static synchronized ConexionBD getInstance() {
        if (instance == null) {
            instance = new ConexionBD();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    private void crearTablaPacientes() {
        String sql = "CREATE TABLE IF NOT EXISTS pacientes ("
                   + " id SERIAL PRIMARY KEY,"
                   + " nombre VARCHAR(100) NOT NULL,"
                   + " apellido VARCHAR(100) NOT NULL,"
                   + " telefono VARCHAR(20),"
                   + " email VARCHAR(100)"
                   + ");";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabla 'pacientes' lista en PostgreSQL.");
        } catch (SQLException e) {
            System.err.println("Error al crear la tabla: " + e.getMessage());
        }
    }
    
    public boolean execute(String sql){
        Statement st = null;
        try {
            st=con.createStatement();
            st.execute(sql);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConexionBD.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        finally {
            try {
                if(st!= null)
                   st.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConexionBD.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}