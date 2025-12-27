package com.android.api.service;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.json.JSONObject;

import com.admin.db.config.DbAccess;
import com.admin.item.bean.Item;


public class ItemListDbOperations {
	

	static Logger log = Logger.getLogger(ItemListDbOperations.class.getName());
	
	public  List<Item> getItem(StringBuffer pincode){
		
		
		
		  List<Item> item=new ArrayList<Item>();
	
		  DbAccess dba=new DbAccess();
		  Connection con=dba.conect();
          
		  try {
			  
        	String data=pincode.toString();
    		
        	
     
            JSONObject json=new JSONObject(data);
    	

    		String pin=json.getString("postal_code");
    
          
         
          Date today=new Date();
          String currentDate=new SimpleDateFormat("yyyy-MM-dd").format(today);
          
          Statement stmt=con.createStatement();
      
          
          
         // String qry = "SELECT * from item i WHERE i.flyer_id IN (select flyer_id  FROM flyer f WHERE merchant_postal_code='"+pin+"' AND valid_to>='"+currentDate+"' AND merchant_id in (SELECT merchant_id FROM payment WHERE payment_status='Paid'))";
          String qry =  "SELECT * from item i WHERE i.flyer_id IN (select flyer_id from flyer WHERE  merchant_postal_code='"+pin+"' AND valid_to>='"+currentDate+"' and merchant_id  in (select merchant_id from payment where payment_status='Paid' and merchant_id in(select m_id from merchant  where marchant_end_date>='"+currentDate+"')))";
          ResultSet rs=stmt.executeQuery(qry);
      	
      while (rs.next()) {
	
	  Item Itembean=new Item();
      Itembean.setMerchantId(rs.getInt("merchant_id"));
      Itembean.setFlyerId(rs.getInt("flyer_id"));
      Itembean.setItemId(rs.getInt("item_id"));
      Itembean.setItemName(rs.getString("item_name"));
      Itembean.setTagNames(rs.getString("tag_names"));
      Itembean.setBrand(rs.getString("brand"));
      Itembean.setCategoryName(rs.getString("category_name"));
      Itembean.setDiscount(rs.getInt("discount"));
      Itembean.setPrice(rs.getInt("price"));
      Itembean.setPath(rs.getString("path"));
      // Itembean.setThumbnail("http://166.62.84.171:8080/FlyerMantra/"+Itembean.getThumbnail());
      Itembean.setThumbnail(URL.getURL()+rs.getString("thumbnail"));
      //  Itembean.setUrl("http://166.62.84.171:8080/FlyerMantra/"+Itembean.getUrl());
      Itembean.setUrl(URL.getURL()+rs.getString("url"));
      Itembean.setValidFrom(rs.getString("valid_from"));
      Itembean.setValidTo(rs.getString("valid_to"));
      Itembean.setUpdatedAt(rs.getString("updated_at"));
      
      Itembean.setYcoordinate(rs.getInt("scaled_ycoordinate"));
      Itembean.setY1coordinate(rs.getInt("scaled_y1coordinate"));
      Itembean.setXcoordinate(rs.getInt("scaled_xcoordinate"));
      Itembean.setX1coordinate(rs.getInt("scaled_x1coordinate"));
      Itembean.setWidth(rs.getInt("scaled_width"));
      Itembean.setHeight(rs.getInt("scaled_height"));
	 
	  item.add(Itembean);
      }

   } 
catch(Exception e)
{
 
    log.error("[getItem] Exception:-  Unable to  Create Item Detail List",e);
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
return item;        
        
  }
	public static void main(String arp[])
	{
		Date date1=new Date();
		Long a=date1.getTime();
		ItemListDbOperations it=new ItemListDbOperations();
		StringBuffer sb=new StringBuffer("{'postal_code':'122001'}");
		System.out.println(it.getItem(sb).get(0).getHeight());
		System.out.println(it.getItem(sb).get(0).getWidth());
		System.out.println(it.getItem(sb).get(0).getXcoordinate());
		System.out.println(it.getItem(sb).get(0).getX1coordinate());
		System.out.println(it.getItem(sb).get(0).getYcoordinate());
		System.out.println(it.getItem(sb).get(0).getY1coordinate());
		Date date2=new Date();
		Long b=date2.getTime();
		System.out.println(b-a);
	}
}
