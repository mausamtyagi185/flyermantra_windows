
package com.android.api.service;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.admin.db.config.DbAccess;
import com.admin.seller.bean.Seller;



public class SellerListDbOperations {
	
	static Logger log = Logger.getLogger(SellerListDbOperations.class.getName());
	
	public  List<Seller> getSellerDetails(){
		
		 String query;
		 List<Seller> sellerDetailList=new ArrayList<Seller>();
		 DbAccess dba1=new DbAccess();
		 Connection con1=dba1.conect();
		 try{ 
			  
			  query="select * from merchant where user_type='2'";
			  
			  PreparedStatement stmt1 = con1.prepareStatement(query);
			  ResultSet rs1=stmt1.executeQuery();
			  while(rs1.next()){ 
				    Seller sellerbean=new Seller();
		    		sellerbean.setAddress(rs1.getString("merchant_address")) ;
		    		sellerbean.setCity(rs1.getString("merchant_city"));
		    		sellerbean.setCompanyName(rs1.getString("marchant_company_name"));
		    		sellerbean.setContactNo(rs1.getString("marchant_contact_no"));
		    		sellerbean.setCountry(rs1.getString("merchant_country"));
		    		sellerbean.setEmail(rs1.getString("marchant_email"));
		    		sellerbean.setEndDate(rs1.getString("marchant_end_date"));
		    		sellerbean.setId(rs1.getInt("m_id"));
		    		sellerbean.setLandmark(rs1.getString("merchant_landmark"));
		    		sellerbean.setLogoPath(rs1.getString("marchant_logo_path"));
		    		//sellerbean.setLogoUrl("http://ecauselist.in:8080/AroundU/"+sellerbean.getLogoUrl());
		    		sellerbean.setLogoUrl(URL.getURL()+rs1.getString("marchant_logo_url"));
		    		
		    		sellerbean.setName(rs1.getString("marchant_name"));
		    		sellerbean.setPostalCode(rs1.getString("merchant_postal_code"));
		    		sellerbean.setRegDate(rs1.getString("marchant_registration_date"));
		    		sellerbean.setStartDate(rs1.getString("marchant_start_date"));
		    		sellerbean.setState(rs1.getString("merchant_state"));
		    		sellerbean.setLatLong(rs1.getString("merchant_latLong"));
		    		sellerbean.setType(rs1.getString("merchant_type"));
		    		
		    		sellerDetailList.add(sellerbean);
				  }  
			  }catch(Exception e){
				  log.error("[getSellerDetails] Exception:-  Unable to Create Seller List",e);
		  		//e.printStackTrace();  
		  	 }
		 finally
		 {
			 try{
			 con1.close();
			 }
			 catch(Exception e)
			 {
				 
			 }
			
		 }
			  
			return sellerDetailList;

	}
	public static void main(String ar[])
	{
		
	}
}
