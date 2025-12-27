package com.admin.seller.service;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;
import com.user.util.UserList;


public class UpdatePaymentInfo {
   
	static Logger log = Logger.getLogger(UpdatePaymentInfo.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	public boolean updatePayment(Seller seller,Payment payment){
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();  
	  	  
          Seller newSeller = (Seller)session.get(Seller.class, seller.getId()); 
          
          
          SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
          
          DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
 		  dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+5:30"));
 		  Date date = new Date();
 		  //System.out.println(dateFormat.format(date));
 		  
 		  String[] sdate=seller.getStartDate().split("/");
 		  String startDate=sdate[2]+"-"+sdate[0]+"-"+sdate[1];
 		  Date d = sdf.parse(startDate+" "+dateFormat.format(date));
 		  newSeller.setStartDate(sdf.format(d));
 		  
 		  System.out.println("===============start"+seller.getStartDate());
 		  String[] edate=seller.getEndDate().split("/");
 		  String endDate=edate[2]+"-"+edate[0]+"-"+edate[1];
 		  d = sdf.parse(endDate+" "+dateFormat.format(date));
 		  newSeller.setEndDate(sdf.format(d));
 		 System.out.println("===============end"+seller.getEndDate());
          
 		 //======================Update Seller Type=======================
 		   newSeller.setType(seller.getType());
 		   session.update(newSeller);
 		  
 		 //=========================update pending payment==================
          String hql = "UPDATE Payment set paymentStatus = :status ,amount = :payable_amount , paymentDate = current_timestamp"  + 
                  " WHERE seller.id = :seller_id and paymentStatus = :current_status";
          Query query = session.createQuery(hql);
		  query.setParameter("status", "Paid");
		  query.setParameter("payable_amount", payment.getAmount());
		  query.setParameter("seller_id", seller.getId());
		  query.setParameter("current_status", "Pending");
		  
		  int result = query.executeUpdate();
		  //System.out.println("Rows affected: " + result);
		  
		//=========================Insert New payment==================
		  if(result==0){
		  Payment newPayment=new Payment();
          newPayment.setAmount(payment.getAmount());
          newPayment.setPaymentStatus("Paid");
         
          newPayment.setSeller(newSeller);
          
  		  session.save(newPayment);
		  }
		  
          tx.commit();
          log.info("[updatePayment] -  Seller Payment Updated");
  		  }catch(Exception e){
  			if (tx!=null) tx.rollback();
  			log.error("[updatePayment] Exception:-  Unable to Update Seller Payment",e);  
  			//e.printStackTrace();  
  		 }
        finally
        {
        	factory.close();
        }
		return true;
	}
	
	
	public boolean requestPayment(Seller seller, Payment payment)
	{
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();  
          Seller newSeller = (Seller)session.get(Seller.class, seller.getId()); 
          SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
          
          DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
 		  dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+5:30"));
 		  Date date = new Date();
 		  //System.out.println(dateFormat.format(date));
 		  
 		  String[] sdate=seller.getStartDate().split("/");
 		  String startDate=sdate[2]+"-"+sdate[0]+"-"+sdate[1];
 		  Date d = sdf.parse(startDate+" "+dateFormat.format(date));
 		  newSeller.setStartDate(sdf.format(d));
 		  
 		  
 		  String[] edate=seller.getEndDate().split("/");
 		  String endDate=edate[2]+"-"+edate[0]+"-"+edate[1];
 		  d = sdf.parse(endDate+" "+dateFormat.format(date));
 		  newSeller.setEndDate(sdf.format(d));
 		  newSeller.setType(seller.getType());
              
 		// Seller newSeller = (Seller)session.get(Seller.class, seller.getId()); 
		
         	
         	 UserList user=new UserList();
         	 
         	
		 		
		 		 if(user.paymentStatus(seller.getId()))
	         	 {
		 			 
		 		    String hql = "UPDATE Payment set amount = :payable_amount , paymentDate = current_timestamp"  + 
		 	                  " WHERE seller.id = :seller_id and paymentStatus = :current_status";
		 		   Query query = session.createQuery(hql);
		 		  query.setParameter("payable_amount", payment.getAmount());
		 		   query.setParameter("seller_id", seller.getId());
				  query.setParameter("current_status", "Pending");
				  
				  int result = query.executeUpdate();
				 
					 
		 		
         	    }
         	        else
         	    {
         	        	  payment.setPaymentStatus("Pending");
        		 		  payment.setSeller(newSeller);
        		 		  payment.setAmount(payment.getAmount());
		 	              session.save(payment);
         	     }
		 		 session.update(newSeller);
        
		 		  tx.commit();
		 		 log.info("[add] - Payment Request Added to DB");
        }
        catch (Exception e) {
           if (tx!=null) tx.rollback();
           log.error("[add] Exception:-  Unable to  Insert Payment Detail",e);
            
           e.printStackTrace(); 
        }
        finally
        {
        	factory.close();
        }
        return true;
		
	}	
	
	
}
