
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Eric Prakarsa Putra
 */
public class Database {
    final String host = "jdbc:mysql://localhost:3306/krs_db";
    final String username = "root";
    final String password = "";
    
    private Connection koneksi(){
        Connection connection = null;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            connection = DriverManager.getConnection(host, username, password);
        }catch (ClassNotFoundException e){
            System.err.println("Class Not Found : " + e.getMessage());
        }catch (SQLException e){
            System.err.println("SQL Error : " + e.getMessage());
        }
        
        return connection;
    }
            
    public Object readDB (String kolom, String tabel, String kondisi){
        Connection con = koneksi();
        
        if (con != null){
            try {
                String query = "SELECT " + kolom + " FROM " + tabel + " WHERE " + kondisi + ";";
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query);
                con.close();
                        
                return rs;
            }catch (SQLException e){
                System.err.println("SQL Error : " + e.getMessage());
            }
        }
        
        return null;
    }
    
    public Object findDB (String kolom, String tabel, Integer id){
        Connection con = koneksi();
        
        if (con != null){
            try {
                String query = "SELECT " + kolom + " FROM " + tabel + " WHERE id = " + id + ";";
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query);
                con.close();
                        
                return rs;
            }catch (SQLException e){
                System.err.println("SQL Error : " + e.getMessage());
            }
        }
        
        return null;
    }
    
    public Object insertDB (String kolom, String tabel, String value){
        Connection con = koneksi();
        
        if (con != null){
            try {
                String query = "INSERT INTO " + tabel + " (" + kolom + ") VALUES (" + value + ");";
                Statement st = con.createStatement();
                Integer rs = st.executeUpdate(query);
                con.close();
                        
                return rs;
            }catch (SQLException e){
                System.err.println("SQL Error : " + e.getMessage());
            }
        }
        
        return null;
    }

    public Object updateDB (String kolom, String tabel, Integer id){
        Connection con = koneksi();
        
        if (con != null){
            try {
                String query = "UPDATE " + tabel + " SET " + kolom + " WHERE ID = " + id + ";";
                Statement st = con.createStatement();
                Integer rs = st.executeUpdate(query);
                con.close();
                        
                return rs;
            }catch (SQLException e){
                System.err.println("SQL Error : " + e.getMessage());
            }
        }
        
        return null;
    }
    
    public Object deleteDB (String tabel, Integer id){
        Connection con = koneksi();
        
        if (con != null){
            try {
                String query = "DELETE FROM " + tabel + " WHERE ID = " + id + ";";
                Statement st = con.createStatement();
                Integer rs = st.executeUpdate(query);
                con.close();
                        
                return rs;
            }catch (SQLException e){
                System.err.println("SQL Error : " + e.getMessage());
            }
        }
        
        return null;
    }
    
    public void iseng(){
        System.err.println('Iseng Saja, Jangan Diikuti')
    }
}
