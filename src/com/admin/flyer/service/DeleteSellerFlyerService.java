package com.admin.flyer.service;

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

import com.admin.flyer.bean.Flyer;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;

public class DeleteSellerFlyerService {

	static Logger log = Logger.getLogger(DeleteSellerFlyerService.class.getName());
	
	Session session=null;
	Transaction tx = null;
	
	SessionFactory factory =null;
	
//=====================================delete Flyer===================================	
public  int delete(int flyerId,String rootPath){
	factory = HibernateUtil.getSessionFactory();
	    session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
	    int merchantId=0;
		
        try {
          
            tx = session.beginTransaction();
            
           
            //=========================delete Flyer From DB==================
            
              Flyer oldFlyer = (Flyer) session.get(Flyer.class, flyerId);
              merchantId=oldFlyer.getMerchantId();//get seller id of deleted flyer
              session.delete(oldFlyer);
            
            //=========================delete Flyer Directory================== 
              
              String directoryPath = rootPath+"flyers\\"+flyerId;
              File file=new File(directoryPath);
              if(file.exists()){
              FileUtils.forceDelete(file);
              }
              
			  tx.commit();
			 
			 log.info("[delete] Info:-  Flyer deleted Successfully");
			  
	        }
	        catch (Exception e) {
	           log.error("[delete] Exception:-  Unable to delete Flyer",e);
	           //e.printStackTrace(); 
	        }
        finally
        {
        	factory.close();
        	
        }
	   
        return merchantId;
	}

}
