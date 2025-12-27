package com.user.util;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.seller.bean.Payment;
import com.admin.seller.bean.Seller;
import com.admin.seller.service.UpdatePaymentInfo;
import com.admin.util.HibernateUtil;



public class UserList {
	static Logger log = Logger.getLogger(UpdatePaymentInfo.class.getName());
	SessionFactory factory =null;
	Session session=null;
	Transaction tx = null;
	
	
public List<Seller> getUser(String userType){
		
		
    ArrayList<Seller> seller=new ArrayList<Seller>();
    
    factory = HibernateUtil.getSessionFactory();
    session = factory.getCurrentSession();
    if(session==null)
    session=factory.openSession();
		
		
     try {
    	 tx = session.beginTransaction();
		        
         Query qry = session.createQuery("from Seller p where userType='"+userType+"'");
		

			List l = qry.list();
			Iterator it = l.iterator();
			while (it.hasNext()) {
				
				
                Object obc = (Object) it.next();
				
				Seller sellerbean=(Seller) obc;
				sellerbean.setUserName(sellerbean.getUserName());
				sellerbean.setContactNo(sellerbean.getContactNo());
				sellerbean.setEmail(sellerbean.getEmail());
				sellerbean.setId(sellerbean.getId());
				sellerbean.setUserType(sellerbean.getUserType());
				sellerbean.setUserPassword(sellerbean.getUserPassword());
				sellerbean.setPostalCode("122001");
				seller.add(sellerbean);
			
				
				tx.commit();
			}
				
			}
		catch(Exception e)
		{
			
		}
		finally{
		  factory.close();
		}
	
     return seller;
			
}
	
	
public List<Seller> getAllUsers(){
		
	ArrayList<Seller> seller=new ArrayList<Seller>();
	
	factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
	if(session==null)
	session = factory.openSession();
	
		try {
			
			   tx = session.beginTransaction();
			        
			   Query qry = session.createQuery("from Seller p");

		       List l = qry.list();
			   Iterator it = l.iterator();
			   while (it.hasNext()) {
			   Object obc = (Object) it.next();
				
			
				Seller sellerbean=(Seller) obc;
				/*sellerbean.setUserName(sellerbean.getUserName());
				sellerbean.setContactNo(sellerbean.getContactNo());
				sellerbean.setEmail(sellerbean.getEmail());
				sellerbean.setId(sellerbean.getId());
				sellerbean.setUserType(sellerbean.getUserType());
				sellerbean.setUserPassword(sellerbean.getUserPassword());
				sellerbean.setAddress(sellerbean.getAddress());
				sellerbean.setName(sellerbean.getName());
				sellerbean.setCompanyName(sellerbean.getCompanyName());
				sellerbean.setLogoUrl(sellerbean.getLogoUrl());
				sellerbean.setLogoPath(sellerbean.getLogoPath());
				
			//	sellerbean.setPostalCode(122001);  */
				
				seller.add(sellerbean);
				
				if (!tx.wasCommitted())
				tx.commit();
			}
		
		
	}
		catch(Exception e)
		{
			 if (tx!=null) tx.rollback();
	           log.error("[userList] Exception:-  Unable to  Return UserList ",e);
			System.out.println(e);
			
		}
		finally{
			factory.close();
		}
		
		return seller;
		
	}
	
	public boolean paymentStatus(int sellerId)
	{
		
		
		factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
		if(session==null)
			
		session = factory.openSession();
		Seller seller;
			try {
				
				
				   tx = session.beginTransaction();
				        
				   Query qry = session.createQuery("from Payment p");
				   List l = qry.list();
				   Iterator it = l.iterator();
				   while (it.hasNext()) {
				   Object obc = (Object) it.next();
				   Payment paymentbean=(Payment) obc;
				    seller=paymentbean.getSeller();
				   if(seller.getId()==sellerId)
				   {
					   if(paymentbean.getPaymentStatus().equals("Pending"))
					   {
						   tx.commit();
						   return true;
						   
					   }
					   
				   }
					   
				   }
				   
				   
				   
			}catch(Exception e)
					{
				 if (tx!=null) tx.rollback();
		           log.error("[userList] Exception:-  Unable to  Return paymentStatus ",e);
				
						System.out.println(e);
						
					}
					finally{
						factory.close();
					}
					
					return false;
					
				}

	public Seller getUserByID(int UserId){
		
		
	    ArrayList<Seller> seller=new ArrayList<Seller>();
	    
	    factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session=factory.openSession();
	    Seller sellerbean=null;
			
	     try {
	    	 tx = session.beginTransaction();
			        
	         Query qry = session.createQuery("from Seller p where id='"+UserId+"'");
			

				List l = qry.list();
				Iterator it = l.iterator();
				while (it.hasNext()) {
					
					
	                Object obc = (Object) it.next();
					
				 sellerbean=(Seller) obc;
					sellerbean.setUserName(sellerbean.getUserName());
					sellerbean.setContactNo(sellerbean.getContactNo());
					sellerbean.setEmail(sellerbean.getEmail());
					sellerbean.setId(sellerbean.getId());
					sellerbean.setUserType(sellerbean.getUserType());
					sellerbean.setUserPassword(sellerbean.getUserPassword());
					sellerbean.setAddress(sellerbean.getAddress());
					sellerbean.setStartDate(sellerbean.getStartDate());
					sellerbean.setEndDate(sellerbean.getEndDate());
					sellerbean.setCity(sellerbean.getCity());
					sellerbean.setCompanyName(sellerbean.getCompanyName());
					sellerbean.setLandmark(sellerbean.getLandmark());
					sellerbean.setLatLong(sellerbean.getLatLong());
					sellerbean.setLogoPath(sellerbean.getLogoPath());
					sellerbean.setLogoUrl(sellerbean.getLogoUrl());
					sellerbean.setCountry(sellerbean.getCountry());
					sellerbean.setName(sellerbean.getName());
					sellerbean.setPostalCode(sellerbean.getPostalCode());
					
					
					
				
					
					tx.commit();
				}
					
				}
			catch(Exception e)
			{
				
			}
			finally{
			  factory.close();
			}
		
	     return sellerbean;
				
	}
		
	
	
}