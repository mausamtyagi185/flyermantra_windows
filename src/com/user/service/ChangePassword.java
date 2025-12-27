package com.user.service;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.seller.bean.Seller;
import com.admin.util.HibernateUtil;

public class ChangePassword {
	
	static Logger log = Logger.getLogger(RegisterUser.class.getName());

	SessionFactory factory =null;
	Session session=null;
	Transaction tx = null;
	
	public boolean updatePassword(Seller seller,String newPassword)
	{
		 factory = HibernateUtil.getSessionFactory();
		    session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
		     try {
		    	 tx = session.beginTransaction();
		    	 
		    	 
		    	 String hql = "UPDATE  Seller set userPassword = :password  WHERE id = :userID";
		    	 Query query = session.createQuery(hql);
				  query.setParameter("password",newPassword);
				  query.setParameter("userID",seller.getId());
				  int result = query.executeUpdate();
				  tx.commit();
				
				  if(result>0)
				  {
					  
					  log.info("[ChangePassword] -  Seller Password Updated Successfully"+newPassword);
					  return true;
				  }
				  
				  
				
				  
				  
				  
		        
				  
		     }
		     catch(Exception e)
		     {
		    	 if (tx!=null) tx.rollback();
		  			log.error("[ChangePassword] Exception:-  Unable to Update Password Detail",e);  
		     }
			return false;
		        
	}
	public static void main(String ar[])
	{
		
	}
}
