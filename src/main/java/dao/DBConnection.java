package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {
        try {
            // 1. Load the Driver
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            // 2. Establish Connection (Change the database name and password)
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/groupscheduler", "root", "RajanPrabhas22#@"); 

        } catch (Exception e) {
            System.err.println("Database Connection Error!");
            e.printStackTrace();
        }
        return con;
    }
}