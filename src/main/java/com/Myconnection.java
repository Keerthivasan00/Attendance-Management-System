package com;

import java.sql.Connection;
import java.sql.DriverManager;

public class Myconnection {
	public static Connection getConnection(){
        Connection con = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/institute_management","root","");
        }catch(Exception ex){
            System.out.println(ex);
        }
        return con;
    }
}
