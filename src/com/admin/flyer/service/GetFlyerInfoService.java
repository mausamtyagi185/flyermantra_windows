package com.admin.flyer.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.flyer.bean.Flyer;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class GetFlyerInfoService {
static Logger log = Logger.getLogger(GetFlyerInfoService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	
public  List<Flyer> getFlyerInfoList(List<Flyer> flyerInfoList,int flyerId){
	factory = HibernateUtil.getSessionFactory();
	    flyerInfoList=new ArrayList<Flyer>();
		
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
          
	          String hql = "FROM Flyer F WHERE F.flyerId = "+flyerId;
	          List<Flyer> resultList = session.createQuery(hql).list();
	          
	          for ( Flyer flyer : resultList ) {
	        	  
	        	  Flyer newFlyer=new Flyer();
	        	  newFlyer.setFlyerId(flyer.getFlyerId());
	        	  newFlyer.setMerchantId(flyer.getMerchantId());
	        	  newFlyer.setMerchantName(flyer.getMerchantName());
	        	  newFlyer.setMerchantCompanyName(flyer.getMerchantCompanyName());
	        	  newFlyer.setMerchantLogo(flyer.getMerchantLogo());
	        	  newFlyer.setMerchantLocation(flyer.getMerchantLocation());
	        	  newFlyer.setMerchantPostalCode(flyer.getMerchantPostalCode());
	        	  newFlyer.setFlyerName(flyer.getFlyerName());
	        	  newFlyer.setTagNames(flyer.getTagNames());
	        	  newFlyer.setTagNames(flyer.getTagNames());
	        	  newFlyer.setCategoryName(flyer.getCategoryName());
	        	  newFlyer.setPriority(flyer.getPriority());
	        	  newFlyer.setWidth(flyer.getWidth());
	        	  newFlyer.setHeight(flyer.getHeight());
	        	  newFlyer.setThumbnail(flyer.getThumbnail());
	        	  newFlyer.setUrl(flyer.getUrl());
	        	  newFlyer.setPath(flyer.getPath());
	        	  String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", flyer.getValidFrom());
	              newFlyer.setValidFrom(validFrom);
	              String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", flyer.getValidTo());
	              newFlyer.setValidTo(validTo);
	              String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", flyer.getUpdatedAt());
	              newFlyer.setUpdatedAt(updatedAt);
	              
	              flyerInfoList.add(newFlyer);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getFlyerInfoList] Exception:-  Unable to Create Flyer List",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
	   
        return flyerInfoList;
	}
}
