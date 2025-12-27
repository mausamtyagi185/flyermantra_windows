package com.admin.promotion.service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.promotion.bean.Promotion;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class DeletePromotionService {
static Logger log = Logger.getLogger(DeletePromotionService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory = null;
	
//=====================================delete Promotion===================================	
public  List<Promotion> delete(List<Promotion> promotionDetailList,int promotionId){
		
	
	factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
           
            //=========================delete Item From DB==================
            
              Promotion promotion = (Promotion) session.get(Promotion.class, promotionId);
              session.delete(promotion);
            
            //=========================delete Item From Directory================== 
              
              String directoryPath = promotion.getPath();
              File file=new File(directoryPath);
              if(file.exists()){
              FileUtils.forceDelete(file);
              }
            
            //===========================================================================  
              
			  tx.commit();
			 
			 log.info("[delete] Info:-  Promotion deleted Successfully");
			 
			 promotionDetailList=getPromotionDetailList(promotionDetailList);
			   
	        }
	        catch (Exception e) {
	           if (tx!=null) tx.rollback();
	           log.error("[delete] Exception:-  Unable to delete Item",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
        return promotionDetailList;
	}

@SuppressWarnings("unchecked")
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
        
		}
		catch (Exception e) {
		   log.error("[getPromotionDetailList] Exception:-  Unable to Promotion List",e);
		 
		   //e.printStackTrace(); 
		   tx.commit();
		}
    finally
    {
    	factory.close();
    	
    }
			return promotionDetailList;
     }
}
