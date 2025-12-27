package com.admin.item.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.item.bean.Item;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class GetItemInfoService {

	static Logger log = Logger.getLogger(GetItemInfoService.class.getName());
	
	SessionFactory factory =null;
	Session session=null;
	Transaction tx = null;
	
	
public  List<Item> getItemInfoList(List<Item> itemInfoList,int itemId){
		
	    itemInfoList=new ArrayList<Item>();
		
	    factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
          
	          String hql = "FROM Item I WHERE I.itemId = "+itemId;
	          List<Item> resultList = session.createQuery(hql).list();
	          
	          for ( Item item : resultList ) {
	        	  
	        	  Item newItem=new Item();
	        	  newItem.setItemId(item.getItemId());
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
	        	  newItem.setWidth(item.getWidth());
	        	  newItem.setHeight(item.getHeight());
	        	  newItem.setThumbnail(item.getThumbnail());
	        	  newItem.setUrl(item.getUrl());
	        	  newItem.setPath(item.getPath());
	        	  String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", item.getValidFrom());
	              newItem.setValidFrom(validFrom);
	              String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", item.getValidTo());
	              newItem.setValidTo(validTo);
	              String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", item.getUpdatedAt());
	              newItem.setUpdatedAt(updatedAt);
	              
	              itemInfoList.add(newItem);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getItemInfoList] Exception:-  Unable to Create Item List",e);
	           //e.printStackTrace(); 
	        }
	        finally{
	        	factory.close();
	        }
	   
        return itemInfoList;
	}
}
