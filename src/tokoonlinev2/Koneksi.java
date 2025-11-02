/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tokoonlinev2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author User
 */
public class Koneksi {
    public static Connection mysqlconfig;
    public static Connection configDB() throws SQLException{
    try{
        String url="jdbc:mysql://localhost/db_tokoonline";
        String username_xamp="root";
        String password_xamp="";
        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
        mysqlconfig = DriverManager.getConnection(url, username_xamp, password_xamp);
    }catch (Exception e){
        System.err.println("Koneksi gagal"+e.getMessage());
    }
    return mysqlconfig;
    }
}
