package com.admin.seller.service;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.seller.bean.FileUploads;
import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;

public class AddSeller {
	static Logger log = Logger.getLogger(AddSeller.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	public boolean add(Seller seller,Payment payment,FileUploads fileUploads,String rootPath){
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
 
          String[] path=new UploadFile().uploadLogo(fileUploads,rootPath);
 		  String imageUrl = path[0];
 		  String imagePath = path[1];
 		  
 		  seller.setLogoUrl(imageUrl);
 		 // seller.setLogoPath(imagePath.replace('/', '\\'));
 		  seller.setLogoPath(imagePath);  //linux
 		
 		  DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
 		  dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+5:30"));
 		  Date date = new Date();
 		  //System.out.println(dateFormat.format(date));
 		  
 		  String[] sdate=seller.getStartDate().split("/");
 		  String startDate=sdate[2]+"-"+sdate[0]+"-"+sdate[1];
 		  seller.setStartDate(startDate+" "+dateFormat.format(date));
 		  
 		  
 		  String[] edate=seller.getEndDate().split("/");
 		  String endDate=edate[2]+"-"+edate[0]+"-"+edate[1];
 		  seller.setEndDate(endDate+" "+dateFormat.format(date));
 		  seller.setUserName(seller.getEmail());
 		  seller.setUserPassword(seller.getContactNo());
 		  seller.setUserType("2"); 
 		  session.save(seller);
 		  
 		  payment.setPaymentStatus("Pending");
 		  payment.setSeller(seller);
 		  
          session.saveOrUpdate(payment);
         
           tx.commit();
           log.info("[add] -  New Seller Added to DB");
        }
        catch (Exception e) {
           if (tx!=null) tx.rollback();
           log.error("[add] Exception:-  Unable to Insert Seller Detail",e);
           //e.printStackTrace(); 
        }
        finally
        {
        	factory.close();
        }
          
        return true;
	}
public boolean update(Seller seller,Payment payment,FileUploads fileUploads,String rootPath){
		
	
	factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          Seller newSeller = (Seller)session.get(Seller.class, seller.getId()); 
          DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
 		  dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+5:30"));
 		  Date date = new Date();
          newSeller.setName(seller.getName());
          newSeller.setContactNo(seller.getContactNo());
          newSeller.setEmail(seller.getEmail());
          newSeller.setCompanyName(seller.getCompanyName());
          newSeller.setAddress(seller.getAddress());
          newSeller.setLandmark(seller.getLandmark());
          newSeller.setCity(seller.getCity());
       
          newSeller.setState(seller.getState());
          newSeller.setCountry(seller.getCountry());
          newSeller.setPostalCode(seller.getPostalCode());
          
          
          
          String[] path=new UploadFile().updateLogo(seller,fileUploads,rootPath);
  		  String imageUrl = path[0];
  		  String imagePath = path[1];
  		  newSeller.setLogoUrl(imageUrl);
          //newSeller.setLogoPath(imagePath.replace('/', '\\'));
          newSeller.setLogoPath(imagePath);   //linux
  		  session.update(newSeller);
	

 		  
 		
      	  tx.commit();
          
           log.info("[add] -  New Seller Added to DB");
        }
        catch (Exception e) {
           if (tx!=null) tx.rollback();
           log.error("[add] Exception:-  Unable to Insert Seller Detail",e);
           //e.printStackTrace(); 
        }
        finally
        {
        	factory.close();
        }
        return true;
	}
public static void main(String r[])
{
	
}
}
