package com.android.api.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.admin.db.config.DbAccess;
import com.admin.flyer.bean.FlyerCategory;


public class CategoryDbOperations {
	
	static Logger log = Logger.getLogger(CategoryDbOperations.class.getName());
	
	public  List<FlyerCategory> getCategory(){
		
		 String query;
		 
		 List<FlyerCategory> flyerCat=new ArrayList<FlyerCategory>();
		 DbAccess dba=new DbAccess();
		 Connection con=dba.conect();
			 try{
			 
			  query="select * from flyer_category";
			  
			  PreparedStatement stmt = con.prepareStatement(query);
			  ResultSet rs=stmt.executeQuery();
			  while(rs.next()){ 
				  FlyerCategory categorybean=new  FlyerCategory();
				  
					 categorybean.setCategoryId(rs.getInt("category_id"));
					 categorybean.setCategoryName(rs.getString("category_name"));
					 categorybean.setFlyerId(rs.getInt("flyer_id"));
					 
					 flyerCat.add(categorybean);
				  }  
			  }catch(Exception e){
				  log.error("[getCategory] Exception:-  Unable to Create Category List",e);
		  		//e.printStackTrace();  
		  	 }
			 finally
			 {
				 try{
				 con.close();
				 }
				 catch(Exception e)
				 {
					 
				 }
			 }
			  
			return flyerCat;
		}


}

	

