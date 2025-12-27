package com.admin.promotion.service;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.promotion.bean.Promotion;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;
import com.opensymphony.xwork2.ActionSupport;

public class UpdatePromotionService  {

static Logger log = Logger.getLogger(UpdatePromotionService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	
public  List<Promotion> updatePromotionInfo(List<Promotion> promotionDetailList,Promotion promotion){
		
	
	factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
           
            //=========================update Promotion Info==================
            
		      String hql = "UPDATE Promotion set title = :promotion_title ,msg = :promotion_msg, updatedAt = current_timestamp"  + 
		            " WHERE id = :promotion_id";
		      Query query = session.createQuery(hql);
		      
			  query.setParameter("promotion_title", promotion.getTitle());
			  query.setParameter("promotion_msg", promotion.getMsg());
			  
			  query.setParameter("promotion_id", promotion.getId());
			  
			  
			  int result = query.executeUpdate();
			  //System.out.println("Rows affected: " + result);
			
			 tx.commit();
			 
			 log.info("[updatePromotionInfo] Info:-  Promotion Info Updated Successfully");
			 
			 //re-send promotion
			 UploadPromotionService.sendNotification(promotion.getFlyerId(),promotion.getTitle(), promotion.getMsg(), promotion.getUrl());
			 
			 promotionDetailList=getPromotionDetailList(promotionDetailList);
			   
	        }
	        catch (Exception e) {
	           if (tx!=null) tx.rollback();
	           log.error("[updatePromotionInfo] Exception:-  Unable to Update Promotion Info",e);
	           //e.printStackTrace(); 
	        } 		        finally
	        {
	        	factory.close();
	        	
	        }
	   
        return promotionDetailList;
	}

public  List<Promotion> getPromotionDetailList(List<Promotion> promotionDetailList){
	
	
	
	factory = HibernateUtil.getSessionFactory();
	    promotionDetailList=new ArrayList<Promotion>();
		
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
	    try {
	      
	        tx = session.beginTransaction();
	        
	        //get previous search query
	        HttpSession newSession=ServletActionContext.getRequest().getSession(false);  
	        String query=(String) newSession.getAttribute("query");
	        
	        String hql = query+" order by P.id desc";
	        List<Promotion> resultList = session.createQuery(hql).list();
	        
	        for ( Promotion oldPromotion : resultList ) {
	      	  
	          Promotion newPromotion=new Promotion();
	          
        	  newPromotion.setId(oldPromotion.getId());
        	  newPromotion.setFlyerId(oldPromotion.getFlyerId());
        	  newPromotion.setTitle(oldPromotion.getTitle());
        	  newPromotion.setMsg(oldPromotion.getMsg());
        	  newPromotion.setUrl(oldPromotion.getUrl());
        	  newPromotion.setPath(oldPromotion.getPath());
        	  String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldPromotion.getUpdatedAt());
        	  newPromotion.setUpdatedAt(updatedAt);
        	  
	          promotionDetailList.add(newPromotion);
	        }
	        tx.commit();
			}
			catch (Exception e) {
			   log.error("[getPromotionDetailList] Exception:-  Unable to Promotion List",e);
			   //e.printStackTrace(); 
			}
        finally
        {
        	factory.close();
        	
        }
				return promotionDetailList;
	   }	
}
