
package com.admin.db.config;
import java.sql.*;  

public class DbAccess {
	
     Connection con = null;
     
     public Connection conect() {
    	 
	    try {
	        Class.forName(DbConfig.DB_DRIVER);
	        con = DriverManager.getConnection(DbConfig.DB_URL + DbConfig.DB_NAME, DbConfig.DB_USER, DbConfig.DB_PASSWORD);
	        if (con == null) {
	            System.out.println("Connection cannot be established");
	        }
	        return con;
	    } catch (Exception e) {
	        System.out.println(e);
	    }
	    return null;
	}

     public void closeConnection() {
    	 
    	    try {
    	    con.close(); 
    	    } catch (Exception e) {
    	        System.out.println(e);
    	    }
    	    
    	}

  }
     


