package com.admin.flyer.service;



import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.flyer.bean.Flyer;
import com.admin.flyer.bean.Search;
import com.admin.seller.bean.Seller;
import com.admin.util.ChangeDateFormat;
import com.admin.util.ChangeParam;
import com.admin.util.HibernateUtil;

public class GetFlyerDetailService {
	
	static Logger log = Logger.getLogger(GetFlyerDetailService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory =null;
	
	@SuppressWarnings("unchecked")
	public  List<Flyer> getFlyerDetail(List<Flyer> flyerList,Search flyerSearch){
		factory = HibernateUtil.getSessionFactory();
		flyerList=new ArrayList<Flyer>();
		
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
             // get dynamic query on basis of Search fields
              String query=SearchFlyer.dynamicSearch(flyerSearch);
              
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
	        	  String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getValidFrom());
	              newFlyer.setValidFrom(validFrom);
	              String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getValidTo());
	              newFlyer.setValidTo(validTo);
	              String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getUpdatedAt());
	              newFlyer.setUpdatedAt(updatedAt);
	              
	              flyerList.add(newFlyer);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getFlyerDetail] Exception:-  Unable to Create Flyer List",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
        return flyerList;
	}
	
// ==========================get encrypted Flyer Ids List===================
	
@SuppressWarnings("unchecked")
public  Map<String,String> getFlyerIdList(Map<String,String> flyerIdMap,Search flyerSearch){
	factory = HibernateUtil.getSessionFactory();
	    flyerIdMap=new HashMap<String, String>();
		
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
             // get dynamic query on basis of Search fields
              String query=SearchFlyer.dynamicSearch(flyerSearch);
              
	          String hql = query+" order by F.flyerId desc";
	          
			  List<Flyer> resultList = session.createQuery(hql).list();
	          
	          for ( Flyer oldFlyer : resultList ) {
	        	  
	        	  String fId=ChangeParam.encrypt(oldFlyer.getFlyerId());
	        	  flyerIdMap.put(Integer.toString(oldFlyer.getFlyerId()), fId);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getFlyerIdList] Exception:-  Unable to Create Flyer Id List",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
	   
        return flyerIdMap;
	}
//================================================================================================
	
public  List<Flyer> getAllFlyerDetail(List<Flyer> allFlyerList){
	factory = HibernateUtil.getSessionFactory();
	allFlyerList=new ArrayList<Flyer>();
		
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
              String hql = "From Flyer order by flyerId DESC";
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
	        	  String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getValidFrom());
	              newFlyer.setValidFrom(validFrom);
	              String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getValidTo());
	              newFlyer.setValidTo(validTo);
	              String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getUpdatedAt());
	              newFlyer.setUpdatedAt(updatedAt);
	              
	              allFlyerList.add(newFlyer);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getFlyerDetail] Exception:-  Unable to Create Flyer List",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
	   
        return allFlyerList;
	}



@SuppressWarnings("unchecked")
public  List<Flyer> getAllSellerFlyerDetail(List<Flyer> allFlyerList){
	factory = HibernateUtil.getSessionFactory();
	allFlyerList=new ArrayList<Flyer>();
		
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
              
           //get seller id from session
            HttpSession newSession=ServletActionContext.getRequest().getSession(false);  
            Seller seller=(Seller) newSession.getAttribute("seller");
            int id=seller.getId();
            
              String hql = "From Flyer where merchantId="+id+" order by flyerId DESC";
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
	        	  String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getValidFrom());
	              newFlyer.setValidFrom(validFrom);
	              String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getValidTo());
	              newFlyer.setValidTo(validTo);
	              String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldFlyer.getUpdatedAt());
	              newFlyer.setUpdatedAt(updatedAt);
	              
	              allFlyerList.add(newFlyer);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getAllSellerFlyerDetail] Exception:-  Unable to Create Flyer List",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
	   
        return allFlyerList;
	}

public Flyer getUploadedFlyer(Flyer flyer){
	factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
    
    Flyer newFlyer=new Flyer();
    
    try {
      
        tx = session.beginTransaction();
	
		Query query = session.createQuery("from Flyer order by flyerId DESC");
		query.setMaxResults(1);
		flyer = (Flyer) query.uniqueResult();
		
		
	  	newFlyer.setFlyerId(flyer.getFlyerId());
	  	newFlyer.setMerchantId(flyer.getMerchantId());
	  	newFlyer.setMerchantName(flyer.getMerchantName());
	  	newFlyer.setMerchantCompanyName(flyer.getMerchantCompanyName());
	  	newFlyer.setMerchantLogo(flyer.getMerchantLogo());
	  	newFlyer.setMerchantLocation(flyer.getMerchantLocation());
	  	newFlyer.setMerchantPostalCode(flyer.getMerchantPostalCode());
	  	newFlyer.setFlyerName(flyer.getFlyerName());
	  	newFlyer.setCategoryName(flyer.getCategoryName());
	  	newFlyer.setPriority(flyer.getPriority());
	  	newFlyer.setWidth(flyer.getWidth());
	  	newFlyer.setHeight(flyer.getHeight());
	  	newFlyer.setThumbnail(flyer.getThumbnail());
	  	newFlyer.setUrl(flyer.getUrl());
	  	newFlyer.setPath(flyer.getPath());
	  	String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", flyer.getValidFrom());
        newFlyer.setValidFrom(validFrom);
        String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", flyer.getValidTo());
        newFlyer.setValidTo(validTo);
        String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", flyer.getUpdatedAt());
        newFlyer.setUpdatedAt(updatedAt);
		
		tx.commit();
		  
		}
		catch (Exception e) {
		  log.error("[getUploadedFlyer] Exception:-  Unable to Get Flyer Details.",e);
		  //e.printStackTrace(); 
		}
    finally
    {
    	factory.close();
    	
    }
	return newFlyer;
}


}
