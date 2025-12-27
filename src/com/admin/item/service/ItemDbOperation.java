package com.admin.item.service;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


import com.admin.item.bean.Item;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;
import com.admin.util.ImageResizer;


public class ItemDbOperation {
	static Logger log = Logger.getLogger(ItemDbOperation.class.getName());
	
	SessionFactory factory =null;
	Session session=null;
	Transaction tx = null;
	
public boolean updateCropItemDb(Item item,String imageUrl,String imageDestination){
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
		  
			  String url = imageUrl;
			  String path = imageDestination;
			  
			  Item newItem=new Item();
	  		  
	  		  newItem.setFlyerId(item.getFlyerId());
	  		  newItem.setMerchantId(item.getMerchantId());
	  		  newItem.setItemName(item.getItemName());
	  		  newItem.setTagNames(item.getTagNames());
	  		  newItem.setCategoryName(item.getCategoryName());
	  		  newItem.setBrand(item.getBrand());
	  		  newItem.setPrice(item.getPrice());
	  		  newItem.setDiscount(item.getDiscount());
	  		  
	  		  newItem.setYcoordinate(item.getYcoordinate());
	  		  newItem.setXcoordinate(item.getXcoordinate());
	  		  newItem.setY1coordinate(item.getY1coordinate());
	  		  newItem.setX1coordinate(item.getX1coordinate());
	  		  int width=item.getX1coordinate()-item.getXcoordinate();
	  		  int height=item.getY1coordinate()-item.getYcoordinate();
	  		  newItem.setWidth(width);
	  		  newItem.setHeight(height);
	  		  
	  		 //======Set scaled height,width,xcoordinate,ycoordinate,x1coordinate,y1coordinate========
	  		  
		  	  int[] scalePercent=ImageResizer.getScalePercent(item.getFlyerId());
		        
	          int widthScalePercent=scalePercent[0];
	          int heightScalePercent=scalePercent[1];
	        
	          int scaledWidth=(width*widthScalePercent)/100;
	          int scaledHeight=(height*heightScalePercent)/100;
	          int scaledXcoordinate=(item.getXcoordinate()*widthScalePercent)/100;
	          int scaledYcoordinate=(item.getYcoordinate()*heightScalePercent)/100;
	          int scaledX1coordinate=(item.getX1coordinate()*widthScalePercent)/100;
	          int scaledY1coordinate=(item.getY1coordinate()*heightScalePercent)/100;
	          
	          newItem.setScaledWidth(scaledWidth);
	          newItem.setScaledHeight(scaledHeight);
	          newItem.setScaledXcoordinate(scaledXcoordinate);
	          newItem.setScaledYcoordinate(scaledYcoordinate);
	          newItem.setScaledX1coordinate(scaledX1coordinate);
	          newItem.setScaledY1coordinate(scaledY1coordinate);
	  		  
	          //============================================================================
	  		  
	  		  newItem.setUrl(url);
	  		  newItem.setPath(path);
	  		  newItem.setThumbnail(url);
	  		  
	  		  DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
	  		  dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+5:30"));
	  		  Date date = new Date();
	  		  
	  		  String validFrom = ChangeDateFormat.format("dd-MM-yyyy", "yyyy-MM-dd", item.getValidFrom());
	  		  newItem.setValidFrom(validFrom+" "+dateFormat.format(date));
	  		  
	  		  
	  		  String validTo = ChangeDateFormat.format("dd-MM-yyyy", "yyyy-MM-dd", item.getValidTo());
	  		  newItem.setValidTo(validTo+" "+dateFormat.format(date));
	  		  
	  		 
	  		  session.save(newItem);
	 	   
	 	      tx.commit();
	 	    
			  log.info("[updateCropItemDb] -  Cropped Item Detail added to database");
			  }catch(Exception e){
				  if (tx!=null) tx.rollback();
				  log.error("[updateCropItemDb] Exception:-  Unable to Insert Cropped Item Detail in DB",e);
				//e.printStackTrace();  
			  }	
	          finally{
	        	factory.close();
	          }
			
        return true;
	}
	

public  List<Item> getItemDetails(List<Item> itemDetailsList,Item item){
		 
		 itemDetailsList=new ArrayList<Item>();
		 
		 factory = HibernateUtil.getSessionFactory();	  
		 session = factory.getCurrentSession();
	     if(session==null)
	     session = factory.openSession();
			
	        try {
	          
	          tx = session.beginTransaction();
	          
	          
	          String hql = "FROM Item I WHERE I.flyerId = "+item.getFlyerId();
	          List<Item> resultList = session.createQuery(hql).list();
	          
	          for ( Item oldItem : resultList ) {
	        	  
	        	  Item newItem=new Item();
	        	  newItem.setItemId(oldItem.getItemId());
	        	  newItem.setFlyerId(oldItem.getFlyerId());
	        	  newItem.setMerchantId(oldItem.getMerchantId());
	        	  newItem.setItemName(oldItem.getItemName());
	        	  newItem.setCategoryName(oldItem.getCategoryName());
	        	  newItem.setBrand(oldItem.getBrand());
	        	  newItem.setPrice(oldItem.getPrice());
	        	  newItem.setDiscount(oldItem.getDiscount());
	        	  newItem.setYcoordinate(oldItem.getYcoordinate());
	        	  newItem.setXcoordinate(oldItem.getXcoordinate());
	        	  newItem.setY1coordinate(oldItem.getY1coordinate());
	        	  newItem.setX1coordinate(oldItem.getX1coordinate());
	        	  newItem.setWidth(oldItem.getWidth());
	        	  newItem.setHeight(oldItem.getHeight());
	        	  newItem.setUrl(oldItem.getUrl());
	        	  newItem.setPath(oldItem.getPath());
	        	  newItem.setThumbnail(oldItem.getThumbnail());
	        	  
	        	  String validFrom = ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldItem.getValidFrom());
		  		  newItem.setValidFrom(validFrom);
		  		  
		  		  String validTo = ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldItem.getValidTo());
		  		  newItem.setValidTo(validTo);
		  		  
		  		  String updatedAt = ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldItem.getUpdatedAt());
		  		  newItem.setUpdatedAt(updatedAt);
	        	  
		  		itemDetailsList.add(newItem);
	          }
	          tx.commit();
	          
			  }catch(Exception e){
				    log.error("[getItemDetails] Exception:-  Unable to Create Item Detail List",e);
		  			//e.printStackTrace();  
		  	 }
	         finally{
	        	factory.close();
	         }
			  
			return itemDetailsList;
		}

}
