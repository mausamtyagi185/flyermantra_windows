package com.admin.flyer.service;



import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.flyer.bean.Flyer;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class UpdateSellerFlyerService {

static Logger log = Logger.getLogger(UpdateSellerFlyerService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	
public  int updateFlyerInfo(Flyer flyer){
	factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
	    
        try {
          
            tx = session.beginTransaction();
            
           
            //=========================update Flyer Info==================
            
		      String hql = "UPDATE Flyer set categoryName = :category_name ,flyerName = :flyer_name,tagNames = :tag_names,validFrom = :valid_from,validTo = :valid_to, updatedAt = current_timestamp"  + 
		            " WHERE flyerId = :flyer_id";
		      Query query = session.createQuery(hql);
			  query.setParameter("category_name", flyer.getCategoryName());
			  query.setParameter("flyer_name", flyer.getFlyerName());
			  query.setParameter("tag_names", flyer.getTagNames());
			  String validFrom=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd HH:mm:ss", flyer.getValidFrom());
			  query.setParameter("valid_from", validFrom);
			  String validTo=ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd HH:mm:ss", flyer.getValidTo());
			  query.setParameter("valid_to", validTo);
			  
			  query.setParameter("flyer_id", flyer.getFlyerId());
			  
			  
			  int result = query.executeUpdate();
			  //System.out.println("Rows affected: " + result);
			
			 tx.commit();
			 
			 log.info("[updateFlyerInfo] Info:-  Flyer Info Updated Successfully");
			   
	        }
	        catch (Exception e) {
	           log.error("[updateFlyerInfo] Exception:-  Unable to Update Flyer Info",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
	   
        return flyer.getMerchantId();
	}
}
