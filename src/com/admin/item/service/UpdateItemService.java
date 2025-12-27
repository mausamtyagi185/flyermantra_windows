package com.admin.item.service;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


import com.admin.item.bean.Item;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class UpdateItemService {

static Logger log = Logger.getLogger(UpdateItemService.class.getName());
	
    SessionFactory factory =null;
	Session session=null;
	Transaction tx = null;
	
public  List<Item> updateItemInfo(List<Item> itemDetailList,Item item){
		
	    factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
           
            //=========================update Item Info==================
            
		      String hql = "UPDATE Item set itemName = :item_name,tagNames = :tag_names ,brand = :brand ,price = :price,discount = :discount, updatedAt = current_timestamp"  + 
		            " WHERE itemId = :item_id";
		      Query query = session.createQuery(hql);
			  query.setParameter("item_name", item.getItemName());
			  query.setParameter("tag_names", item.getTagNames());
			  query.setParameter("brand", item.getBrand());
			  query.setParameter("price", item.getPrice());
			  query.setParameter("discount", item.getDiscount());
			  
			  query.setParameter("item_id", item.getItemId());
			  
			  
			  int result = query.executeUpdate();
			  //System.out.println("Rows affected: " + result);
			
			 tx.commit();
			 
			 log.info("[updateItemInfo] Info:-  Item Info Updated Successfully");
			 
			 itemDetailList=getItemDetailList(itemDetailList);
			   
	        }
	        catch (Exception e) {
	           if (tx!=null) tx.rollback();
	           log.error("[updateItemInfo] Exception:-  Unable to Update Item Info",e);
	           //e.printStackTrace(); 
	        }
	        finally{
		    	factory.close();
		    }
	   
        return itemDetailList;
	}

public  List<Item> getItemDetailList(List<Item> itemDetailList){
	
		itemDetailList=new ArrayList<Item>();
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
	    try {
	      
	        tx = session.beginTransaction();
	        
	        //get previous search query
	        HttpSession newSession=ServletActionContext.getRequest().getSession(false);  
	        String query=(String) newSession.getAttribute("itemQuery");
	        
	        String hql = query+" order by I.itemId desc";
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
	      	  newItem.setThumbnail(oldItem.getThumbnail());
	      	  newItem.setUrl(oldItem.getUrl());
	      	  newItem.setPath(oldItem.getPath());
	      	  String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldItem.getValidFrom());
	          newItem.setValidFrom(validFrom);
	          String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldItem.getValidTo());
	          newItem.setValidTo(validTo);
	          String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldItem.getUpdatedAt());
	          newItem.setUpdatedAt(updatedAt);
	            
	          itemDetailList.add(newItem);
	        }
	        tx.commit();
			}
			catch (Exception e) {
			   log.error("[getItemDetailList] Exception:-  Unable to Item List",e);
			   //e.printStackTrace(); 
			}
		    finally{
		    	factory.close();
		    }
				return itemDetailList;
	   }
}
