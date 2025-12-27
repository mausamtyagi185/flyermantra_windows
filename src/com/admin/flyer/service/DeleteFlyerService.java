package com.admin.flyer.service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.apache.struts2.ServletActionContext;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.admin.flyer.bean.Flyer;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class DeleteFlyerService {
static Logger log = Logger.getLogger(DeleteFlyerService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory=null;
//=====================================delete Flyer===================================	
public  List<Flyer> delete(List<Flyer> flyerDetailList,int flyerId,String rootPath){
	    factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
            tx = session.beginTransaction();
            
           
            //=========================delete Flyer From DB==================
            
              Flyer flyer = (Flyer) session.get(Flyer.class, flyerId);
              session.delete(flyer);
            
            //=========================delete Flyer Directory================== 
              
              String directoryPath = rootPath+"flyers\\"+flyerId;
              File file=new File(directoryPath);
              if(file.exists()){
              FileUtils.forceDelete(file);
              }
              
			  tx.commit();
			 
			 log.info("[delete] Info:-  Flyer deleted Successfully");
			 
			 flyerDetailList=getFlyerDetailList(flyerDetailList);
			   
	        }
	        catch (Exception e) {
	           log.error("[delete] Exception:-  Unable to delete Flyer",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
        return flyerDetailList;
	}

public  List<Flyer> getFlyerDetailList(List<Flyer> flyerDetailList){
	factory = HibernateUtil.getSessionFactory();
	flyerDetailList=new ArrayList<Flyer>();
//	
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
	
    try {
      
        tx = session.beginTransaction();
        
        //get previous search query
        HttpSession newSession=ServletActionContext.getRequest().getSession(false);  
        String query=(String) newSession.getAttribute("flyerQuery");
        
        String hql = query+" order by F.flyerId desc";
        List<Flyer> resultList = session.createQuery(hql).list();
        
        for ( Flyer oldFlyer : resultList ) {
      	  
      	  Flyer newFlyer=new Flyer();
      	  newFlyer.setFlyerId(oldFlyer.getFlyerId());
      	  newFlyer.setMerchantId(oldFlyer.getMerchantId());
      	  newFlyer.setMerchantName(oldFlyer.getMerchantName());
      	  newFlyer.setMerchantCompanyName(oldFlyer.getMerchantCompanyName());
      	  newFlyer.setMerchantLogo(oldFlyer.getMerchantLogo());
      	  newFlyer.setMerchantLocation(oldFlyer.getMerchantLocation());
      	  newFlyer.setMerchantPostalCode(oldFlyer.getMerchantPostalCode());
      	  newFlyer.setFlyerName(oldFlyer.getFlyerName());
      	  newFlyer.setCategoryName(oldFlyer.getCategoryName());
      	  newFlyer.setPriority(oldFlyer.getPriority());
      	  newFlyer.setWidth(oldFlyer.getWidth());
      	  newFlyer.setHeight(oldFlyer.getHeight());
      	  newFlyer.setThumbnail(oldFlyer.getThumbnail());
      	  newFlyer.setUrl(oldFlyer.getUrl());
      	  newFlyer.setPath(oldFlyer.getPath());
      	  String validFrom=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldFlyer.getValidFrom());
          newFlyer.setValidFrom(validFrom);
          String validTo=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldFlyer.getValidTo());
          newFlyer.setValidTo(validTo);
          String updatedAt=ChangeDateFormat.format("yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy", oldFlyer.getUpdatedAt());
          newFlyer.setUpdatedAt(updatedAt);
            
          flyerDetailList.add(newFlyer);
        }
        
		}
		catch (Exception e) {
		   log.error("[getFlyerDetailList] Exception:-  Unable to Flyer List",e);
		   //e.printStackTrace(); 
		}
    finally
    {
    	factory.close();
    	
    }
			return flyerDetailList;
     }
}
