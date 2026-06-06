/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import java.sql.*;
/**
 *
 * @author Jex
 */
public class ConnectionProvider {
    public static Connection getCon(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/studentgradingsystem?allowPublicKeyRetrieval=true&useSSL=false";
            Connection con = DriverManager.getConnection(url, "root", "Alone09012005");
            return con;
        }  
        
        catch(Exception e) {
            e.printStackTrace();
                    return null; 
            }
        }
    }
    

