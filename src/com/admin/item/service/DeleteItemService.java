package com.admin.item.service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.item.bean.Item;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class DeleteItemService {
static Logger log = Logger.getLogger(DeleteItemService.class.getName());
	
    SessionFactory factory =null;
	Session session=null;
	Transaction tx = null;
	
//=====================================delete Item===================================	
public  List<Item> delete(List<Item> itemDetailList,int itemId){
		
	    factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
           
            //=========================delete Item From DB==================
            
              Item item = (Item) session.get(Item.class, itemId);
              session.delete(item);
            
            //=========================delete Item From Directory================== 
              
              String directoryPath = item.getPath();
              File file=new File(directoryPath);
              if(file.exists()){
              FileUtils.forceDelete(file);
              }
            
              directoryPath = item.getPath().replaceAll(".jpg", "_hdpi.jpg");
              file=new File(directoryPath);
              if(file.exists()){
              FileUtils.forceDelete(file);
              }
              
              directoryPath = item.getPath().replaceAll(".jpg", "_mdpi.jpg");
              file=new File(directoryPath);
              if(file.exists()){
              FileUtils.forceDelete(file);
              }
              
              directoryPath = item.getPath().replaceAll(".jpg", "_ldpi.jpg");
              file=new File(directoryPath);
              if(file.exists()){
              FileUtils.forceDelete(file);
              }
            //===========================================================================  
              
			  tx.commit();
			 
			 log.info("[delete] Info:-  Item deleted Successfully");
			 
			 itemDetailList=getItemDetailList(itemDetailList);
			   
	        }
	        catch (Exception e) {
	           if (tx!=null) tx.rollback();
	           log.error("[delete] Exception:-  Unable to delete Item",e);
	           //e.printStackTrace(); 
	        }
	        finally{
		    	factory.close();
		    }
	   
        return itemDetailList;
	}

@SuppressWarnings("unchecked")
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
