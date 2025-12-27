package com.admin.item.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.item.bean.Item;
import com.admin.flyer.bean.Flyer;
import com.admin.flyer.bean.Search;
import com.admin.flyer.service.SearchFlyer;
import com.admin.seller.bean.Seller;
import com.admin.util.ChangeDateFormat;
import com.admin.util.ChangeParam;
import com.admin.util.HibernateUtil;

public class GetItemDetailService {
static Logger log = Logger.getLogger(GetItemDetailService.class.getName());
	
	    SessionFactory factory =null;
		Session session=null;
		Transaction tx = null;
	
@SuppressWarnings("unchecked")
public  List<Item> getItemDetail(List<Item> itemList,Search itemSearch){
		
		itemList=new ArrayList<Item>();
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
             // get dynamic query on basis of Search fields
              String query=SearchItem.dynamicSearch(itemSearch);
              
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
	              
	              itemList.add(newItem);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getItemDetail] Exception:-  Unable to Create Item List",e);
	           //e.printStackTrace(); 
	        }
	        finally{
	        	factory.close();
	        }
	   
        return itemList;
	}

	// ==========================get encrypted Item Ids List===================
	
@SuppressWarnings("unchecked")
public  Map<String,String> getItemIdList(Map<String,String> itemIdMap,Search itemSearch){
			
		    itemIdMap=new HashMap<String, String>();
			
		    factory = HibernateUtil.getSessionFactory();
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	          
	            tx = session.beginTransaction();
	            
	             // get dynamic query on basis of Search fields
	              String query=SearchItem.dynamicSearch(itemSearch);
	              
		          String hql = query+" order by I.itemId desc";
		          
				  List<Item> resultList = session.createQuery(hql).list();
		          
		          for ( Item oldItem : resultList ) {
		        	  
		        	  String id=ChangeParam.encrypt(oldItem.getItemId());
		        	  itemIdMap.put(Integer.toString(oldItem.getItemId()), id);
		          }
		          
				 tx.commit();
				   
		        }
		        catch (Exception e) {
		           log.error("[getItemIdList] Exception:-  Unable to Create Item Id List",e);
		           //e.printStackTrace(); 
		        }
		        finally{
		        	factory.close();
		        }
		   
	        return itemIdMap;
		}
	//================================================================================================
	
	
	
public  List<Item> getAllItemDetail(List<Item> allItemList){
		
    allItemList=new ArrayList<Item>();
	
    factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
              String hql = "From Item order by itemId desc";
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
	              
	              allItemList.add(newItem);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getItemDetail] Exception:-  Unable to Create Item List",e);
	           //e.printStackTrace(); 
	        }
	        finally{
	        	factory.close();
	        }
	   
        return allItemList;
	}
   
   
public  List<Item> getAllSellerItemDetail(List<Item> allItemList){
		
	    allItemList=new ArrayList<Item>();
		
	    factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
			
	        try {
	          
	            tx = session.beginTransaction();
	            
	          //get seller id from session
	            HttpSession newSession=ServletActionContext.getRequest().getSession(false);  
	            Seller seller=(Seller) newSession.getAttribute("seller");
	            int id=seller.getId();
	            
	              String hql = "From Item where merchantId="+id+" order by itemId desc";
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
		              
		              allItemList.add(newItem);
		          }
		          
				 tx.commit();
				   
		        }
		        catch (Exception e) {
		           log.error("[getAllSellerItemDetail] Exception:-  Unable to Create Item List",e);
		           //e.printStackTrace(); 
		        }
		        finally{
		        	factory.close();
		        }
		   
	        return allItemList;
		}

}
