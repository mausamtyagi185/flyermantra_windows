package com.user.service;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;




public class RegisterUser {
	
static Logger log = Logger.getLogger(RegisterUser.class.getName());

SessionFactory factory =null;
Session session=null;
Transaction tx = null;

public boolean register(Seller seller)
	{
	    factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
	     try {
	    	 tx = session.beginTransaction();
	        
	          seller.setUserName(seller.getUserName());
	          seller.setEmail(seller.getEmail());
	          seller.setUserPassword(seller.getUserPassword());
	          seller.setContactNo(seller.getContactNo());
	          seller.setUserType("2");
	   
	          session.save(seller);
	          tx.commit();
	 
		
		
	}
	     catch (Exception e) {
	           if (tx!=null) tx.rollback();
	           log.error("[add] Exception:-  Unable to  Seller Detail",e);
	           //e.printStackTrace(); 
	        }
	        finally{
	        	factory.close();
	        }
	          
	        return true;
	}
	

}
