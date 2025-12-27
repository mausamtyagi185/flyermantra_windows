package com.admin.flyer.service;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.flyer.bean.Flyer;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class UpdateFlyerService {

static Logger log = Logger.getLogger(UpdateFlyerService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	
public  List<Flyer> updateFlyerInfo(List<Flyer> flyerDetailList,Flyer flyer){
	factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
           
            //=========================update Flyer Info==================
            
		      String hql = "UPDATE Flyer set categoryName = :category_name ,flyerName = :flyer_name,tagNames = :tag_names,validFrom = :valid_from,validTo = :valid_to, updatedAt = current_timestamp"  + 
		            " WHERE flyerId = :flyer_id";
		      Query query = session.createQuery(hql);
			  query.setParameter("category_name", flyer.getCategoryName());
			  query.setParameter("flyer_name", flyer.getFlyerName());
			  query.setParameter("tag_names", flyer.getTagNames());
			  String validFrom=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd HH:mm:ss", flyer.getValidFrom());
			  query.setParameter("valid_from", validFrom);
			  String validTo=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd HH:mm:ss", flyer.getValidTo());
			  query.setParameter("valid_to", validTo);
			  
			  query.setParameter("flyer_id", flyer.getFlyerId());
			  
			  
			  int result = query.executeUpdate();
			  //System.out.println("Rows affected: " + result);
			
			 tx.commit();
			 
			 log.info("[getFlyerInfoList] Info:-  Flyer Info Updated Successfully");
			 
			 flyerDetailList=getFlyerDetailList(flyerDetailList,flyer);
			   
	        }
	        catch (Exception e) {
	           log.error("[getFlyerInfoList] Exception:-  Unable to Update Flyer Info",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
        return flyerDetailList;
	}

public  List<Flyer> getFlyerDetailList(List<Flyer> flyerDetailList,Flyer flyer){
	factory = HibernateUtil.getSessionFactory();
	flyerDetailList=new ArrayList<Flyer>();
	
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
	
    try {
      
        tx = session.beginTransaction();
        
        //get previous search query
        HttpSession newSession=ServletActionContext.getRequest().getSession(false);  
        String query=(String) newSession.getAttribute("flyerQuery");
        
        String hql = query+" order by F.flyerId DESC";
        List<Flyer> resultList = session.createQuery(hql).list();
        
        for ( Flyer oldFlyer : resultList ) {
      	  
      	  Flyer newFlyer=new Flyer();
      	  newFlyer.setFlyerId(oldFlyer.getFlyerId());
      	  newFlyer.setMerchantId(oldFlyer.getMerchantId());
      	  newFlyer.setMerchantName(oldFlyer.getMerchantName());
      	  newFlyer.setMerchantCompanyName(oldFlyer.getMerchantCompanyName());
      	  newFlyer.setMerchantLogo(oldFlyer.getMerchantLogo());
      	  newFlyer.setMerchantLocation(oldFlyer.getMerchantLocation());
      	  newFlyer.setMerchantPostalCode(oldFlyer.getMerchantPostalCode());
      	  newFlyer.setFlyerName(oldFlyer.getFlyerName());
      	  newFlyer.setCategoryName(oldFlyer.getCategoryName());
      	  newFlyer.setPriority(oldFlyer.getPriority());
      	  newFlyer.setWidth(oldFlyer.getWidth());
      	  newFlyer.setHeight(oldFlyer.getHeight());
      	  newFlyer.setThumbnail(oldFlyer.getThumbnail());
      	  newFlyer.setUrl(oldFlyer.getUrl());
      	  newFlyer.setPath(oldFlyer.getPath());
      	  String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldFlyer.getValidFrom());
          newFlyer.setValidFrom(validFrom);
          String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldFlyer.getValidTo());
          newFlyer.setValidTo(validTo);
          String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldFlyer.getUpdatedAt());
          newFlyer.setUpdatedAt(updatedAt);
            
          flyerDetailList.add(newFlyer);
        }
        tx.commit();
		}
		catch (Exception e) {
		   log.error("[getFlyerDetailList] Exception:-  Unable to Flyer List",e);
		   //e.printStackTrace(); 
		}
    finally
    {
    	factory.close();
    	
    }
			return flyerDetailList;
     }
}
