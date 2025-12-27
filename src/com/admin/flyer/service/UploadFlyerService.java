package com.admin.flyer.service;


import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.TimeZone;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.FileImageOutputStream;

import org.apache.log4j.Logger;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Projections;

import com.admin.flyer.bean.FileUploads;
import com.admin.flyer.bean.Flyer;
import com.admin.flyer.bean.FlyerCategory;
import com.admin.flyer.bean.Thumbnail;
import com.admin.util.ChangeDateFormat;
import com.admin.util.HibernateUtil;
import com.admin.util.ImageResizer;



public class UploadFlyerService {

	    static Logger log = Logger.getLogger(UploadFlyerService.class.getName());
		
		Session session=null;
		Transaction tx = null;
		
		SessionFactory factory = null;
		
public boolean uploadFlyer(Flyer flyer,FileUploads uploadFiles,String rootPath){
		
		//======================================Insert Flyer Details=================================================
	        
	        factory = HibernateUtil.getSessionFactory();
			session = factory.getCurrentSession();
		    if(session==null)
		    session = factory.openSession();
			
	        try {
	          
	          tx = session.beginTransaction();
	          
	          DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
	  		  dateFormat.setTimeZone(TimeZone.getTimeZone("GMT+5:30"));
	  		  Date date = new Date();
	  		  
	          String validFrom = ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", flyer.getValidFrom());
	          flyer.setValidFrom(validFrom+" "+dateFormat.format(date));
	          
	          String validTo = ChangeDateFormat.format("MM/dd/yyyy", "yyyy-MM-dd", flyer.getValidTo());
	          flyer.setValidTo(validTo+" "+dateFormat.format(date));
	         
	          session.save(flyer);
	          
			   tx.commit();
			  
			  //update flyer url,path,height,width in Flyer DB
			   updateFlyerDetails(flyer,uploadFiles,rootPath);
			   
			  //add flyer Category to Flyer_category Table
			   addFlyerCategory(flyer);
			   
	           log.info("[uploadFlyer] -  New Flyer Added to DB");
	        }
	        catch (Exception e) {
	           if (tx!=null) tx.rollback();
	           log.error("[uploadFlyer] Exception:-  Unable to Insert Flyer Detail",e);
	           //e.printStackTrace(); 
	        }
	        finally
	        {
	        	factory.close();
	        	
	        }
		return true;
	}
	
public boolean updateFlyerDetails(Flyer flyer,FileUploads uploadFiles,String rootPath){
	
	factory = HibernateUtil.getSessionFactory();
	session = factory.getCurrentSession();
    if(session==null)
    session = factory.openSession();
    
    try {
	      
		tx = session.beginTransaction();
		
	    //===================update flyer url,path,height,width in Flyer DB=========================
        String[] path=new UploadFile().uploadFlyer(uploadFiles,rootPath);
		String imageUrl = path[0];
		String imagePath = path[1];
	          
	    flyer.setUrl(imageUrl);
	  //flyer.setPath(imagePath.replace('/', '\\'));
	    flyer.setPath(imagePath);  //linux
		       
	    BufferedImage bimg = ImageIO.read(new File(imagePath));
	    flyer.setWidth(bimg.getWidth());
	    flyer.setHeight(bimg.getHeight());
	    
	    session.saveOrUpdate(flyer);
	    //===========================================================================================
	    
	    tx.commit();
	    log.info("[updateFlyerDetails] - Flyer Details Updated Successfully.");
	    }catch(Exception e){
	    	if (tx!=null) tx.rollback(); 
	        log.error("[updateFlyerDetails] Exception:-  Unable to Update Flyer Detail.",e); 
	        //e.printStackTrace();
	   }
    finally
    {
    	factory.close();
    	
    }
	return true;
}

public boolean addFlyerCategory(Flyer flyer){
	factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
	    
	    try {
		      
			tx = session.beginTransaction();
			
			//================Get Flyer Max Id================================================ 
		    Criteria criteria = session.createCriteria(Flyer.class).setProjection(Projections.max("flyerId"));
		    Integer maxFlyerId = (Integer)criteria.uniqueResult();
		    
		    //==================Insert Flyer Category==============
		    FlyerCategory category=new FlyerCategory();
		    
		    category.setCategoryName(flyer.getCategoryName());
		    category.setFlyerId(maxFlyerId);
		    
		    session.save(category);
		    
		    tx.commit();
		    log.info("[addFlyerCategory] - New Category added to DB");
		    }catch(Exception e){
		    	if (tx!=null) tx.rollback(); 
		        log.error("[addFlyerCategory] Exception:-  Unable to Insert Category",e); 
		        //e.printStackTrace();
		   }
        finally
        {
        	factory.close();
        	
        }
	    
	  
		return true;
	}  
	

     //========================Create Thumbnail with Cropped Image======================================

public boolean createThumbnail(Flyer flyer,Thumbnail thumbnail,String rootPath){
	factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
        try {
          
          tx = session.beginTransaction();
          
          String imageSource =flyer.getPath();  
			
	  	  DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
		  Date date = new Date();
		  String now=dateFormat.format(date);
		  String imageExtension=".jpg";
		  String imageName =now+imageExtension;
		  new File(rootPath+"flyers/"+flyer.getFlyerId()+"/thumbnail/").mkdirs();
		  String imageUrl="flyers/"+flyer.getFlyerId()+"/thumbnail/"+imageName;
	     //String imageDestination=(rootPath+imageUrl).replace('/', '\\');
	      String imageDestination=(rootPath+imageUrl); //linux
		  
		  
		  BufferedImage originalImage = ImageIO.read(new File(imageSource));
		  BufferedImage cropped_image = originalImage.getSubimage(thumbnail.getXcoordinate(), thumbnail.getYcoordinate(), thumbnail.getWidth(), thumbnail.getHeight());
		  
		  File outputfile = new File(imageDestination);
		  ImageIO.write(cropped_image, "JPG", outputfile);
		  
		  //================================Create Thumbnail with Good Quality====================
		  
	    	 int scaledWidth=thumbnail.getWidth();
    		 int scaledHeight=thumbnail.getHeight();
    		 
	    	 ImageResizer.resize(imageDestination, imageDestination, scaledWidth, scaledHeight);
		  
		//===============================Thumbnail in different quality=======================================
		   	 Iterator iter = ImageIO.getImageWritersByFormatName("jpeg");  
		     ImageWriter writer = (ImageWriter)iter.next();  
		     ImageWriteParam iwp = writer.getDefaultWriteParam();  
		     iwp.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);  

	         FileInputStream inputStream = new FileInputStream(imageDestination);  
	         BufferedImage originalImg = ImageIO.read(inputStream);
	         
	         iwp.setCompressionQuality(0.5f);  
	         IIOImage image1 = new IIOImage(originalImg, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(rootPath+"flyers/"+flyer.getFlyerId()+"/thumbnail/"+now+"_hdpi.jpg")));
	         writer.write(null, image1, iwp);
	         
	         iwp.setCompressionQuality(0.3f);  
	         IIOImage image2 = new IIOImage(originalImg, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(rootPath+"flyers/"+flyer.getFlyerId()+"/thumbnail/"+now+"_mdpi.jpg")));
	         writer.write(null, image2, iwp);
	         
	         iwp.setCompressionQuality(0.1f);  
	         IIOImage image3 = new IIOImage(originalImg, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(rootPath+"flyers/"+flyer.getFlyerId()+"/thumbnail/"+now+"_ldpi.jpg")));
	         writer.write(null, image3, iwp);
	      
	       //===============================Update Thumbnail in DB=======================================
		 
	         String hql = "UPDATE Flyer set thumbnail = :thumbnail " + 
	                  " WHERE flyerId = :flyer_id ";
	          Query query = session.createQuery(hql);
			  query.setParameter("thumbnail", imageUrl);
			  query.setParameter("flyer_id", flyer.getFlyerId());
			  
			  int result = query.executeUpdate();
	         
		   tx.commit();
		 
           log.info("[createThumbnail] -  Thumbnail details updated Successfully.");
        }
        catch (Exception e) {
           if (tx!=null) tx.rollback();
           log.error("[createThumbnail] Exception:-  Unable to Update Thumbnail details.",e);
           //e.printStackTrace(); 
        }
        finally
        {
        	factory.close();
        	
        }
	return true;
}


//========================Create Full Size Thumbnail======================================

public boolean createFullSizeThumbnail(Flyer flyer,String rootPath){
//	  
	
	factory = HibernateUtil.getSessionFactory();
		session = factory.getCurrentSession();
	    if(session==null)
	    session = factory.openSession();
		
       try {
         
         tx = session.beginTransaction();
         
         String imageSource =flyer.getPath();  
			
	  	  DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
		  Date date = new Date();
		  String now=dateFormat.format(date);
		  String imageExtension=".jpg";
		  String imageName =now+imageExtension;
		  new File(rootPath+"flyers/"+flyer.getFlyerId()+"/thumbnail/").mkdirs();
		  String imageUrl="flyers/"+flyer.getFlyerId()+"/thumbnail/"+imageName;
		//  String imageDestination=(rootPath+imageUrl).replace('/', '\\');
		 
		  String imageDestination=(rootPath+imageUrl);  //linux file path
		  //================================Create Thumbnail==================
		   
	    	 int scaledWidth=309;
   		     int scaledHeight=246;
	    	
	    	 ImageResizer.resize(imageSource, imageDestination, scaledWidth, scaledHeight);
		  
		//===============================Thumbnail in different quality=======================================
		   	 Iterator iter = ImageIO.getImageWritersByFormatName("jpeg");  
		     ImageWriter writer = (ImageWriter)iter.next();  
		     ImageWriteParam iwp = writer.getDefaultWriteParam();  
		     iwp.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);  

	         FileInputStream inputStream = new FileInputStream(imageDestination);  
	         BufferedImage originalImg = ImageIO.read(inputStream);
	         
	         iwp.setCompressionQuality(0.5f);  
	         IIOImage image1 = new IIOImage(originalImg, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(rootPath+"flyers/"+flyer.getFlyerId()+"/thumbnail/"+now+"_hdpi.jpg")));
	         writer.write(null, image1, iwp);
	         
	         iwp.setCompressionQuality(0.3f);  
	         IIOImage image2 = new IIOImage(originalImg, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(rootPath+"flyers/"+flyer.getFlyerId()+"/thumbnail/"+now+"_mdpi.jpg")));
	         writer.write(null, image2, iwp);
	         
	         iwp.setCompressionQuality(0.1f);  
	         IIOImage image3 = new IIOImage(originalImg, null, null);  
	         writer.setOutput(new FileImageOutputStream(new File(rootPath+"flyers/"+flyer.getFlyerId()+"/thumbnail/"+now+"_ldpi.jpg")));
	         writer.write(null, image3, iwp);
	      
	       //===============================Update Thumbnail in DB=======================================
		 
	         String hql = "UPDATE Flyer set thumbnail = :thumbnail " + 
	                  " WHERE flyerId = :flyer_id ";
	          Query query = session.createQuery(hql);
			  query.setParameter("thumbnail", imageUrl);
			  query.setParameter("flyer_id", flyer.getFlyerId());
			  
			  int result = query.executeUpdate();
	         
		   tx.commit();   
		 
          log.info("[createThumbnail] -  Thumbnail details updated Successfully.");
       }
       catch (Exception e) {
          if (tx!=null) tx.rollback();
          log.error("[createThumbnail] Exception:-  Unable to Update Thumbnail details.",e);
          //e.printStackTrace(); 
       }
       
       finally
       {
       	factory.close();
       	
       }
	return true;
}	


}
