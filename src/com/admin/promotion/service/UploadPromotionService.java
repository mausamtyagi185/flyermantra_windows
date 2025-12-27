package com.admin.promotion.service;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.json.simple.JSONObject;

import com.admin.flyer.bean.FileUploads;
import com.admin.flyer.service.UploadFile;
import com.admin.promotion.bean.Promotion;
import com.admin.util.DeviceList;
import com.admin.util.HibernateUtil;
import com.android.api.service.URL;
import com.google.android.gcm.server.Message;
import com.google.android.gcm.server.MulticastResult;
import com.google.android.gcm.server.Sender;



public class UploadPromotionService {

	
	
    static Logger log = Logger.getLogger(UploadPromotionService.class.getName());
	
		Session session=null;
		Transaction tx = null;
		
		SessionFactory factory = null;
		//=============================upload promotion details===============================================
		public boolean uploadPromotionDetails(Promotion promo, FileUploads uploadFiles,String rootPath)
		{
			factory = HibernateUtil.getSessionFactory();
			int result=0;
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
		    
		    try {
			      
				tx = session.beginTransaction();
		        String[] path=new UploadFile().uploadPromotion(uploadFiles,rootPath);
				String imageUrl = path[0];
				String imagePath = path[1];
			    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				Date date = new Date();
				promo.setUpdatedAt(dateFormat.format(date));
			    promo.setUrl(imageUrl);
			   // promo.setPath(imagePath.replace('/', '\\'));    
			    promo.setPath(imagePath); //for linux
			    String url=URL.getURL()+promo.getUrl();  
			    result=sendNotification(promo.getFlyerId(),promo.getTitle(),promo.getMsg(),url);
		        if(result!=0)
		         {
		        	     session.save(promo);
					     tx.commit();
				         return true;
				
		         }
			   
			     
			   log.info("[uploadFlyer] -  Promotion  Added to DB");
	           }
	           catch (Exception e) {
	           if (tx!=null) tx.rollback();
	           log.error("[uploadFlyer] Exception:-  Unable to Insert Promotion Detail",e);
	           
	        }
	           finally
	          {
	        	factory.close();
	        	
	           }
	        
	           return false;
			
			
		}
		
		
		
		
		
		public static int sendNotification(int flyerId,String title,String msg,String url)
		{
			  int error =0;
              int success=0;
              int total= 0;  
			try{
				 
				DeviceList device=new DeviceList();
				   
				   JSONObject json=new JSONObject();

				   json.put("flyerId",flyerId);
				   json.put("title",title);
				   json.put("msg", msg);
				   json.put("url",url);
				   
				   Sender sender = new Sender("AIzaSyD9GblH8c9qCBqDhLPKMca3dH8JsY4cgjg");
				     List<String> devicesList = device.getAllDevice();
				     
				   //  devicesList.add("APA91bEnCMHpCH1IcpzjQx6JhoXOXtDtJ_pJMolRZ--Sa5vzYypuxxXA4NGqxRIfYiwFdijDe0vaw8bPjNK2PE3HhrCzlM9R2dqtyr-bHO1x9m1dwOOHh0I");
				    // String data = "hello this is app testing !!!!!! to check push notification";
				     Message message = new Message.Builder()
				                        .collapseKey("1")
				                        .timeToLive(3)
				                        .delayWhileIdle(true)
				                       
				                        .addData("message",
				                                json.toString())
				                        .build();
				    MulticastResult result = sender.send(message, devicesList,1);
				                sender.send(message, devicesList, 1);
			
				                log.info("[UploadPromotionServices] - Promotiom messages status :"+ result.toString());
				                System.out.println(result.toString());
				                System.out.println(json.toString());
				                System.out.println(result.getSuccess());
				                  
				                if (result.getResults() != null) {
				                	
				                	
				                	 error = result.getFailure();
				                     success=result.getSuccess();
				                    total= result.getTotal();
				                    int canonicalRegId = result.getCanonicalIds();
				                    if (canonicalRegId != 0) {
				                 //  System.out.println("hi...");
				                    }
				                } else {
				                    
				                    
				               //     System.out.println(error);
				                }
				             

				}
			   catch(Exception e)
			   {
				  
				   log.error("[updateFlyerDetails] Exception:-  Unable to Update Promotion Detail.",e); 
				 //  System.out.println(e);
			   }
			   return  success;
		}
}







