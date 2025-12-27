package com.android.api.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

import org.apache.log4j.Logger;
import org.json.JSONObject;

import com.admin.db.config.DbAccess;
import com.admin.flyer.bean.Flyer;

public class FlyerDbOperations {

	
	static Logger log = Logger.getLogger(FlyerDbOperations.class.getName());
	
	

	
	public  List<Flyer> getFlyer(StringBuffer pincode){
		
		
		List<Flyer> flyer=new ArrayList<Flyer>();
		 
		
		String data=pincode.toString();
		
		 DbAccess dba=new DbAccess();
		  Connection con=dba.conect();
        try {
        	
      	JSONObject json=new JSONObject(data);
    	//System.out.println("check...."+data);
      	
    	String pin=json.getString("postal_code");
    	
          
         Date today=new Date();
  
         Statement stmt=con.createStatement();
//       
          
  		String currentDate=new SimpleDateFormat("yyyy-MM-dd").format(today);
  	
  	String  qry = "select * from flyer WHERE  merchant_postal_code='"+pin+"' AND valid_to>='"+currentDate+"' and merchant_Id  in (select merchant_id from payment where payment_status='Paid' and merchant_id in(select m_id from merchant  where marchant_end_date>='"+currentDate+"'))";
  	ResultSet rs=stmt.executeQuery(qry);
  	
  	
  		
      while (rs.next()) {
	 
	 Flyer flyerbean=new Flyer();
	 flyerbean.setFlyerId(rs.getInt("flyer_id"));
	 flyerbean.setFlyerName(rs.getString("flyer_name"));
	 flyerbean.setTagNames(rs.getString("tag_names"));
	 flyerbean.setAvailableFrom(rs.getString("available_from"));
	 flyerbean.setAvailableTo(rs.getString("available_to"));
	 flyerbean.setCategoryName(rs.getString("category_name"));
	 flyerbean.setHeight(rs.getInt("height"));
	 flyerbean.setMerchantCompanyName(rs.getString("merchant_company_name"));
	 flyerbean.setMerchantId(rs.getInt("merchant_id"));
	 flyerbean.setMerchantLocation(rs.getString("merchant_location"));
	 flyerbean.setMerchantLogo(URL.getURL()+rs.getString("merchant_logo"));
	 flyerbean.setMerchantName(rs.getString("merchant_name"));
	 flyerbean.setMerchantPostalCode(rs.getString("merchant_postal_code"));
	 flyerbean.setPath(rs.getString("path"));
	 flyerbean.setPriority(rs.getInt("priority"));
	 // flyerbean.setThumbnail("http://166.62.84.171:8080/FlyerMantra/"+flyerbean.getThumbnail());
	 flyerbean.setThumbnail(URL.getURL()+rs.getString("thumbnail"));
	 
	 
	 String[] fileName=rs.getString("url").split(Pattern.quote("."));
	 String extension=fileName[1];
	 String newUrl=rs.getString("url").replaceAll("."+extension, "_720."+extension);
	 
	 //flyerbean.setUrl("http://166.62.84.171:8080/FlyerMantra/"+flyerbean.getUrl());
	 flyerbean.setUrl(URL.getURL()+newUrl);
	 
	 flyerbean.setValidFrom(rs.getString("valid_from"));
	 flyerbean.setValidTo(rs.getString("valid_to"));
	 flyerbean.setWidth(rs.getInt("width"));
	 flyerbean.setUpdatedAt(rs.getString("updated_at"));
	 
     flyer.add(flyerbean);   
		
	}
     
        }
      catch(Exception e)
		{
    	  
    	  log.error("[getFlyer] Exception:-  Unable to  Send Flyer Detail",e);
    	    e.printStackTrace();
    	 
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
        
       
        	
    		
        
      return flyer;
	}
	
	public static void main(String arp[])
	{
		FlyerDbOperations it=new FlyerDbOperations();
		StringBuffer sb=new StringBuffer("{'postal_code':'122001'}");
		System.out.println(it.getFlyer(sb).size());
		
	}
	
}
