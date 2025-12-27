package com.admin.seller.service;



import java.util.ArrayList;

import java.util.Iterator;
import java.util.List;
import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;


public class GetSellerDetails {
	static Logger log = Logger.getLogger(GetSellerDetails.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	@SuppressWarnings("unchecked")
	public  List<Seller> getSellerDetails(List<Seller> sellerDetailList){
        
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          
           sellerDetailList=session.createQuery("from com.admin.seller.bean.Seller").list();
        
          tx.commit();
       }
       catch (Exception e) {
          if (tx!=null) tx.rollback();
          log.error("[getSellerDetails] Exception:-  Unable to Create Seller Detail List",e);
          //e.printStackTrace(); 
       }
		  
        finally
        {
        	factory.close();
        }
		return sellerDetailList;
	}
	
	
	public  List<Seller> getSellerDetailById(List<Seller> sellerDetailList,int sellerId ){
        
		
		factory = HibernateUtil.getSessionFactory();
		 sellerDetailList=new ArrayList<Seller>();
		
		 session = factory.getCurrentSession();
	     if(session==null)
	     session = factory.openSession();
		
         try {
        	
         tx = session.beginTransaction();

         Seller oldSeller = (Seller) session.get(Seller.class, sellerId);
         
        
         Seller newSeller=new Seller(); 

         newSeller.setId(oldSeller.getId());
         newSeller.setName(oldSeller.getName());
         newSeller.setContactNo(oldSeller.getContactNo());
         newSeller.setEmail(oldSeller.getEmail());
         newSeller.setCompanyName(oldSeller.getCompanyName());
         newSeller.setAddress(oldSeller.getAddress());
         newSeller.setLandmark(oldSeller.getLandmark());
         newSeller.setCity(oldSeller.getCity());
         newSeller.setState(oldSeller.getState());
         newSeller.setCountry(oldSeller.getCountry());
         newSeller.setPostalCode(oldSeller.getPostalCode());
         newSeller.setLatLong(oldSeller.getLatLong());
         newSeller.setType(oldSeller.getType());
         newSeller.setLogoUrl(oldSeller.getLogoUrl());
         newSeller.setLogoPath(oldSeller.getLogoPath());
         
         String dateTime=oldSeller.getRegDate().substring(0, oldSeller.getRegDate().indexOf(' '));
         String[] arr=dateTime.split("-");
         String paymentDate=arr[2]+"/"+arr[1]+"/"+arr[0];
         newSeller.setRegDate(paymentDate);
         
         dateTime=oldSeller.getStartDate().substring(0, oldSeller.getStartDate().indexOf(' '));
         arr=dateTime.split("-");
         String Start = arr[2]+"/"+arr[1]+"/"+arr[0];
         newSeller.setStartDate(Start);
         
         dateTime=oldSeller.getEndDate().substring(0, oldSeller.getEndDate().indexOf(' '));
         arr=dateTime.split("-");
         String end =arr[2]+"/"+arr[1]+"/"+arr[0];
         newSeller.setEndDate(end);
         sellerDetailList.add(newSeller);
         
		 tx.commit();
			
	       }
	       catch (Exception e) {
	          if (tx!=null) tx.rollback();
	          log.error("[getSellerDetailById] Exception:-  Unable to Create Seller Detail List",e);
	          //e.printStackTrace(); 
	       }
			  
         finally
	        {
	        	factory.close();
	        }
			return sellerDetailList;
		}
	
	public  List<Seller> getSellerDetailsByContactNo(List<Seller> sellerDetailList,String contactNo ){
        
		factory = HibernateUtil.getSessionFactory();
		sellerDetailList=new ArrayList<Seller>();
		
		 session = factory.getCurrentSession();
	     if(session==null)
	     session = factory.openSession();
		
        try {
       	
        tx = session.beginTransaction();

        String hql = "FROM Seller S WHERE S.contactNo = '"+contactNo+"'";
        
        List result = session.createQuery(hql).list(); 
        
        for (Iterator iterator = result.iterator(); iterator.hasNext();){
        	
        	Seller oldSeller = (Seller) iterator.next(); 
        	
        	Seller newSeller=new Seller(); 

            newSeller.setId(oldSeller.getId());
            newSeller.setName(oldSeller.getName());
            newSeller.setContactNo(oldSeller.getContactNo());
            newSeller.setEmail(oldSeller.getEmail());
            newSeller.setCompanyName(oldSeller.getCompanyName());
            newSeller.setAddress(oldSeller.getAddress());
            newSeller.setLandmark(oldSeller.getLandmark());
            newSeller.setCity(oldSeller.getCity());
            newSeller.setState(oldSeller.getState());
            newSeller.setCountry(oldSeller.getCountry());
            newSeller.setPostalCode(oldSeller.getPostalCode());
            newSeller.setLatLong(oldSeller.getLatLong());
            newSeller.setType(oldSeller.getType());
            newSeller.setLogoUrl(oldSeller.getLogoUrl());
            newSeller.setLogoPath(oldSeller.getLogoPath());
            
            String dateTime=oldSeller.getRegDate().substring(0, oldSeller.getRegDate().indexOf(' '));
            String[] arr=dateTime.split("-");
            String paymentDate=arr[2]+"/"+arr[1]+"/"+arr[0];
            newSeller.setRegDate(paymentDate);
            
            dateTime=oldSeller.getStartDate().substring(0, oldSeller.getStartDate().indexOf(' '));
            arr=dateTime.split("-");
            String Start = arr[2]+"/"+arr[1]+"/"+arr[0];
            newSeller.setStartDate(Start);
            
            dateTime=oldSeller.getEndDate().substring(0, oldSeller.getEndDate().indexOf(' '));
            arr=dateTime.split("-");
            String end =arr[2]+"/"+arr[1]+"/"+arr[0];
            newSeller.setEndDate(end);
            sellerDetailList.add(newSeller);
            
        }
			
		
		 tx.commit();
			
	       }
	       catch (Exception e) {
	          if (tx!=null) tx.rollback();
	          log.error("[getSellerDetailsByContactNo] Exception:-  Unable to Create Seller Detail List",e);
	          //e.printStackTrace(); 
	       }
        finally
        {
        	factory.close();
        }
			  
			  
			return sellerDetailList;
		}
	
	
	
	public  List<Seller> getSellerDetailsByName(List<Seller> sellerDetailList,String name ){
        
		
		factory = HibernateUtil.getSessionFactory();
		 sellerDetailList=new ArrayList<Seller>();
		
		 session = factory.getCurrentSession();
	     if(session==null)
	     session = factory.openSession();
		
       try {
      	
       tx = session.beginTransaction();
       
       Criteria cr = session.createCriteria(Seller.class);
       Criterion result = Restrictions.ilike("name","%"+name+"%");
       cr.add(result);
       
       List sellerList = cr.list(); 
       
       for (Iterator iterator = sellerList.iterator(); iterator.hasNext();){
       	
       	Seller oldSeller = (Seller) iterator.next(); 
       	
       	Seller newSeller=new Seller(); 

           newSeller.setId(oldSeller.getId());
           newSeller.setName(oldSeller.getName());
           newSeller.setContactNo(oldSeller.getContactNo());
           newSeller.setEmail(oldSeller.getEmail());
           newSeller.setCompanyName(oldSeller.getCompanyName());
           newSeller.setAddress(oldSeller.getAddress());
           newSeller.setLandmark(oldSeller.getLandmark());
           newSeller.setCity(oldSeller.getCity());
           newSeller.setState(oldSeller.getState());
           newSeller.setCountry(oldSeller.getCountry());
           newSeller.setPostalCode(oldSeller.getPostalCode());
           newSeller.setLatLong(oldSeller.getLatLong());
           newSeller.setType(oldSeller.getType());
           newSeller.setLogoUrl(oldSeller.getLogoUrl());
           newSeller.setLogoPath(oldSeller.getLogoPath());
           
           String dateTime=oldSeller.getRegDate().substring(0, oldSeller.getRegDate().indexOf(' '));
           String[] arr=dateTime.split("-");
           String paymentDate=arr[2]+"/"+arr[1]+"/"+arr[0];
           newSeller.setRegDate(paymentDate);
           
           dateTime=oldSeller.getStartDate().substring(0, oldSeller.getStartDate().indexOf(' '));
           arr=dateTime.split("-");
           String Start = arr[2]+"/"+arr[1]+"/"+arr[0];
           newSeller.setStartDate(Start);
           
           dateTime=oldSeller.getEndDate().substring(0, oldSeller.getEndDate().indexOf(' '));
           arr=dateTime.split("-");
           String end =arr[2]+"/"+arr[1]+"/"+arr[0];
           newSeller.setEndDate(end);
           sellerDetailList.add(newSeller);
           
       }
			
		
		 tx.commit();
			
	       }
	       catch (Exception e) {
	          if (tx!=null) tx.rollback();
	          log.error("[getSellerDetailsByName] Exception:-  Unable to Create Seller Detail List",e);
	          //e.printStackTrace(); 
	       }
       finally
       {
       	factory.close();
       }
			  
			return sellerDetailList;
		}
	

	//========================Get Seller Payment Details===================================
	
	public  List<Payment> getSellerPaymentDetailById(List<Payment> sellerPaymentDetailList,int sellerId ){
		factory = HibernateUtil.getSessionFactory();
		 sellerPaymentDetailList=new ArrayList<Payment>();
		
		 session = factory.getCurrentSession();
	     if(session==null)
	     session = factory.openSession();
		
        try {
       	
        tx = session.beginTransaction();

        
        
                   List<Seller> sellerList = session.createQuery("FROM Seller where id="+sellerId).list();
        
         
        
                    for (Iterator iterator = sellerList.iterator(); iterator.hasNext();) {
        
                        Seller oldSeller = (Seller) iterator.next();
        
                        List<Payment> paymentList = new ArrayList<Payment>();
                        
                        paymentList = oldSeller.getPayment();
                        
                        for (Payment payment : paymentList) {
        
                        	 Seller newSeller=new Seller(); 

                             newSeller.setId(oldSeller.getId());
                             newSeller.setName(oldSeller.getName());
                             newSeller.setContactNo(oldSeller.getContactNo());
                             newSeller.setEmail(oldSeller.getEmail());
                             newSeller.setCompanyName(oldSeller.getCompanyName());
                             newSeller.setAddress(oldSeller.getAddress());
                             newSeller.setLandmark(oldSeller.getLandmark());
                             newSeller.setCity(oldSeller.getCity());
                             newSeller.setState(oldSeller.getState());
                             newSeller.setCountry(oldSeller.getCountry());
                             newSeller.setPostalCode(oldSeller.getPostalCode());
                             newSeller.setLatLong(oldSeller.getLatLong());
                             newSeller.setType(oldSeller.getType());
                             newSeller.setLogoUrl(oldSeller.getLogoUrl());
                             newSeller.setLogoPath(oldSeller.getLogoPath());
                             
                             String dateTime=oldSeller.getRegDate().substring(0, oldSeller.getRegDate().indexOf(' '));
                             String[] arr=dateTime.split("-");
                             String paymentDate=arr[2]+"/"+arr[1]+"/"+arr[0];
                             newSeller.setRegDate(paymentDate);
                             
                             dateTime=oldSeller.getStartDate().substring(0, oldSeller.getStartDate().indexOf(' '));
                             arr=dateTime.split("-");
                             String Start = arr[2]+"/"+arr[1]+"/"+arr[0];
                             newSeller.setStartDate(Start);
                             
                             dateTime=oldSeller.getEndDate().substring(0, oldSeller.getEndDate().indexOf(' '));
                             arr=dateTime.split("-");
                             String end =arr[2]+"/"+arr[1]+"/"+arr[0];
                             newSeller.setEndDate(end);
                             
                             Payment newPayment=new Payment();
                             newPayment.setPaymentNo(payment.getPaymentNo());
                             newPayment.setPaymentDate(payment.getPaymentDate());
                             newPayment.setAmount(payment.getAmount());
                             newPayment.setPaymentStatus(payment.getPaymentStatus());
                             
                             newPayment.setSeller(newSeller);
                             
                             
                             sellerPaymentDetailList.add(newPayment);
                             
                        }
        
                    }
                    
		 tx.commit();
			
	       }
	       catch (Exception e) {
	          if (tx!=null) tx.rollback();
	          log.error("[getSellerPaymentDetailById] Exception:-  Unable to Create Seller Payment Detail List",e);
	          //e.printStackTrace(); 
	       }
			  
        finally
        {
        	factory.close();
        }
			return sellerPaymentDetailList;
		}
	
	
}
