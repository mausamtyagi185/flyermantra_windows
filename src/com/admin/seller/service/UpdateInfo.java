package com.admin.seller.service;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.seller.bean.FileUploads;
import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;


public class UpdateInfo {
	
    static Logger log = Logger.getLogger(UpdateInfo.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	public boolean update(Seller seller,FileUploads fileUploads,String rootPath){
		factory = HibernateUtil.getSessionFactory();
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	          
	          tx = session.beginTransaction();
	          
	          Seller newSeller = (Seller)session.get(Seller.class, seller.getId()); 
	          
	          newSeller.setName(seller.getName());
	          newSeller.setContactNo(seller.getContactNo());
	          newSeller.setEmail(seller.getEmail());
	          newSeller.setCompanyName(seller.getCompanyName());
	          newSeller.setAddress(seller.getAddress());
	          newSeller.setLandmark(seller.getLandmark());
	          newSeller.setCity(seller.getLandmark());
	          newSeller.setCity(seller.getCity());
	          newSeller.setState(seller.getState());
	          newSeller.setCountry(seller.getCountry());
	       //   newSeller.setPostalCode(seller.getPostalCode());
	          
	          
	          String[] path=new UploadFile().updateLogo(seller,fileUploads,rootPath);
	  		  String imageUrl = path[0];
	  		  String imagePath = path[1];
	  		  newSeller.setLogoUrl(imageUrl);
	         // newSeller.setLogoPath(imagePath.replace('/', '\\'));
	  		newSeller.setLogoPath(imagePath); //for linux
	  		session.update(newSeller);
		
		tx.commit();
		log.info("[updateSeller(seller,path)] -  Seller Info Updated");
     }
     catch (Exception e) {
        if (tx!=null) tx.rollback();
        log.error("[updateSeller(seller,path)] Exception:-  Unable to Update Seller Info",e);
        //e.printStackTrace(); 
     }
	        finally
	        {
	        	factory.close();
	        }
		return true;
	}
	
	public boolean update(Seller seller){
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          
          Seller newSeller = (Seller)session.get(Seller.class, seller.getId()); 
          
          newSeller.setName(seller.getName());
          newSeller.setContactNo(seller.getContactNo());
          newSeller.setEmail(seller.getEmail());
          newSeller.setCompanyName(seller.getCompanyName());
          newSeller.setAddress(seller.getAddress());
          newSeller.setLandmark(seller.getLandmark());
         
          //newSeller.setCity(seller.getCity());
          newSeller.setState(seller.getState());
          newSeller.setCountry(seller.getCountry());
          newSeller.setPostalCode(seller.getPostalCode());
          newSeller.setLatLong(seller.getLatLong());
          
  		  
  		session.update(newSeller);
	
	tx.commit();
	log.info("[updateSeller(seller)] -  Seller Info Updated");
 }
 catch (Exception e) {
    if (tx!=null) tx.rollback();
    log.error("[updateSeller(seller)] Exception:-  Unable to Update Seller Info",e);
    //e.printStackTrace(); 
 }  finally
 {
 	factory.close();
 }
   
	return true;
}
	public boolean updateSeller(Seller seller,FileUploads fileUploads, String rootPath)
	{
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          Seller newSeller = (Seller)session.get(Seller.class, seller.getId()); 
          newSeller.setContactNo(seller.getContactNo());
          newSeller.setEmail(seller.getEmail());
          newSeller.setCompanyName(seller.getCompanyName());
          if(fileUploads!=null){
          String[] path=new UploadFile().updateLogo(seller,fileUploads,rootPath);
  		  String imageUrl = path[0];
  		  String imagePath = path[1];
  		  newSeller.setLogoUrl(imageUrl);
          //newSeller.setLogoPath(imagePath.replace('/', '\\'));
  		 newSeller.setLogoPath(imagePath);  //linux
          }
          session.update(newSeller);
          tx.commit();
        }
        catch (Exception e) {
            if (tx!=null) tx.rollback();
            log.error("[updateSeller(seller)] Exception:-  Unable to Update Seller Info",e);
            //e.printStackTrace(); 
         }
        finally
        {
        	factory.close();
        }
		return true;
	}
	  	
}
