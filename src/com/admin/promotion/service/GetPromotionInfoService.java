package com.admin.promotion.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.promotion.bean.Promotion;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class GetPromotionInfoService {
static Logger log = Logger.getLogger(GetPromotionInfoService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
	
public  List<Promotion> getPromotionInfoList(List<Promotion> promotionInfoList,int promotionId){
		
	
	factory = HibernateUtil.getSessionFactory();
	    promotionInfoList=new ArrayList<Promotion>();
		
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
          
	          String hql = "FROM Promotion P WHERE P.id = "+promotionId;
	          List<Promotion> resultList = session.createQuery(hql).list();
	          
	          for ( Promotion promotion : resultList ) {
	        	  
	        	  Promotion newPromotion=new Promotion();
	        	  newPromotion.setId(promotion.getId());
	        	  newPromotion.setFlyerId(promotion.getFlyerId());
	        	  newPromotion.setTitle(promotion.getTitle());
	        	  newPromotion.setMsg(promotion.getMsg());
	        	  newPromotion.setUrl(promotion.getUrl());
	        	  newPromotion.setPath(promotion.getPath());
	        	  String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "dd-MM-yyyy", promotion.getUpdatedAt());
	        	  newPromotion.setUpdatedAt(updatedAt);
	        	  
	        	  promotionInfoList.add(newPromotion);
	          }
	          
			 tx.commit();
			   
	        }
	        catch (Exception e) {
	           log.error("[getItemInfoList] Exception:-  Unable to Create Promotion List",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
        return promotionInfoList;
	}
}
