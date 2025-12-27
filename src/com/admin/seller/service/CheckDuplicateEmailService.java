package com.admin.seller.service;

import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;

public class CheckDuplicateEmailService {
static Logger log = Logger.getLogger(CheckDuplicateEmailService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	@SuppressWarnings("unchecked")
	public  int checkDuplicateEmail(Seller seller){
        
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
	    int result=0;
	    
        try {
          
          tx = session.beginTransaction();
          
          List<Seller> resultList=session.createQuery("from Seller S where S.email='"+seller.getEmail()+"'").list();
          result=resultList.size();
          tx.commit();
       }
       catch (Exception e) {
          if (tx!=null) tx.rollback();
          log.error("[checkDuplicateEmail] Exception:-  Unable to Check Duplicate Seller",e);
          //e.printStackTrace(); 
       }
        finally
        {
        	factory.close();
        }
		  
		return result;
	}
}
