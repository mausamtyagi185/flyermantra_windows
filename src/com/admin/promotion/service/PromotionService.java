package com.admin.promotion.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.promotion.bean.Promotion;
import com.admin.promotion.bean.Search;
import com.admin.util.ChangeDateFormat;
import com.admin.util.ChangeParam;
import com.admin.util.HibernateUtil;

public class PromotionService {

static Logger log = Logger.getLogger(PromotionService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	
	@SuppressWarnings("unchecked")
	public  List<Promotion> getAllPromotionList(List<Promotion> promotionList,Search promotionSearch){
		
		
		
		factory = HibernateUtil.getSessionFactory();
		promotionList=new ArrayList<Promotion>();
		
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
            
             // get dynamic query on basis of Search fields
              String query=SearchPromotion.dynamicSearch(promotionSearch);
	          String hql = query+" order by P.id desc";
	          List<Promotion> resultList = session.createQuery(hql).list();
	          
	          for ( Promotion oldPromotion : resultList ) {
	        	  
	        	  Promotion newPromotion=new Promotion();
	        	  newPromotion.setId(oldPromotion.getId());
	        	  newPromotion.setTitle(oldPromotion.getTitle());
	        	  newPromotion.setMsg(oldPromotion.getMsg());
	        	  newPromotion.setUrl(oldPromotion.getUrl());
	        	  newPromotion.setPath(oldPromotion.getPath());
	        	  newPromotion.setFlyerId(oldPromotion.getFlyerId());
	        	  String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", oldPromotion.getUpdatedAt());
	              newPromotion.setUpdatedAt(updatedAt);
	              
	              promotionList.add(newPromotion);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getAllPromotions] Exception:-  Unable to Create Promotion List",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
        return promotionList;
	}
	
	// ==========================get encrypted Promotion Ids List===================
	
	@SuppressWarnings("unchecked")
	public  Map<Integer,String> getPromoIdList(Map<Integer,String> promoIdMap,Search promotionSearch){
			
		
		factory = HibernateUtil.getSessionFactory();
		    promoIdMap=new HashMap<Integer, String>();
			
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	          
	            tx = session.beginTransaction();
	            
	             // get dynamic query on basis of Search fields
	              String query=SearchPromotion.dynamicSearch(promotionSearch);
	              
		          String hql = query+" order by P.id desc";
		          
				  List<Promotion> resultList = session.createQuery(hql).list();
		          
		          for ( Promotion oldPromotion : resultList ) {
		        	  
		        	  String pi=ChangeParam.encrypt(oldPromotion.getId());
		        	  promoIdMap.put(oldPromotion.getId(), pi);
		          }
		          
				 tx.commit();
				   
		        }
		        catch (Exception e) {
		           log.error("[getPromoIdList] Exception:-  Unable to Create Flyer Id List",e);
		           //e.printStackTrace(); 
		        }
	        finally
	        {
	        	factory.close();
	        	
	        }
	        return promoIdMap;
		}

}
